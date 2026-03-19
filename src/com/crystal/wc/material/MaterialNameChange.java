package com.crystal.wc.material;

import com.lcs.wc.flextype.AttributeValueList;
import com.lcs.wc.flextype.FlexType;
import com.lcs.wc.flextype.FlexTypeAttribute;
import com.lcs.wc.material.LCSMaterial;
import com.lcs.wc.util.FormatHelper;
import com.lcs.wc.util.LCSException;

import wt.fc.PersistenceHelper;
import wt.fc.WTObject;
import wt.method.MethodContext;
import wt.util.WTException;

public class MaterialNameChange {

	/**
	 * This method will change the name of the material It is working on PRE_PRESIST
	 * so it will change the name in both the cases - i.e. in case of material
	 * update as well as in case of material create
	 * 
	 * It is setting the name = [Structure + Presentation + Knit Characteristic]
	 * 
	 * @param obj
	 * @throws Exception
	 */
	public static void changeMaterialName(WTObject obj) throws Exception {
		LCSMaterial material = (LCSMaterial) (obj);

		FlexType getFlexType = material.getFlexType();

		String structureValue = "";
		String presentation = "";
		String knitChar = "";

		if (material.getValue("cvStructure") != null) {
			structureValue = material.getValue("cvStructure").toString();
		}

		if (material.getValue("cvPresentation") != null) {
			presentation = material.getValue("cvPresentation").toString();
		}

		if (material.getValue("cvknitchar") != null) {
			knitChar = material.getValue("cvknitchar").toString();
		}

		// Get the display value for cvStructure
		String displayValueStructure = getSingleDisplayValue(getFlexType, "cvStructure", structureValue);

		// Get the display value for cvPresentation
		String displayValuePresentation = getSingleDisplayValue(getFlexType, "cvPresentation", presentation);

		// Get the display value for cvknitchar
		String displayValueKnitChar = getSingleDisplayValue(getFlexType, "cvknitchar", knitChar);

		// Concatenate the display values
		String combinedName = "";
		if (displayValueStructure != null) {
			combinedName += displayValueStructure + " ";
		}
		if (displayValuePresentation != null) {
			combinedName += displayValuePresentation + " ";
		}
		if (displayValueKnitChar != null) {
			combinedName += displayValueKnitChar;
		}
		// System.out.println("COMBINED NAME [structure + presentation + knitchar] : " +
		// combinedName);

		// Set the combined name as the value for "name" in material
		material.setValue("name", combinedName);
	}

	public static String getSingleDisplayValue(final FlexType materialFlexType, final String attrKey,
			final String attrValue) throws WTException {

		String displayValue = "";
		if (FormatHelper.hasContentAllowZero(attrValue)) {
			final FlexTypeAttribute flexAtt = materialFlexType.getAttribute(attrKey);

			final AttributeValueList attList = flexAtt.getAttValueList();

			displayValue = attList.getValueFromValueStore(attrValue, "VALUE");
		}

		// System.out.println("getSingleDisplayValue's displayValue : " + displayValue);
		return displayValue;
	}

	/**
	 * This method is changing the cvCodeSap WHILE UPDATING THE MATERIAL
	 * 
	 * 
	 * @param obj
	 * @throws Exception
	 */
	// IF RUNNING THE UTILITY FOR THIS THEN DISABLE THIS CODE - UTILITY IS DOING
	// THIS THIS TASK ONLY
	// THIS METHOD IF FOR SINGLE SINGLE MATERIAL UPDATE
	public static void codeSap(WTObject obj) throws Exception {
		LCSMaterial material = (LCSMaterial) (obj);

		try {
			// Condition 1 : only for FABRICS materials
			if (material.getFlexType().getFullNameDisplay().contains("Apparel\\Fabric")) {

				Object codeSAP = material.getValue("cvCodeSAP");

				// Convert Object to Double
				double codeSAPDouble = ((Number) codeSAP).doubleValue();

				// Convert double to long using rounding
				long codeSAPLong = Math.round(codeSAPDouble);

				if (!(codeSAPLong >= 51100000L && codeSAPLong <= 51999999L)) {

					String sourcing = material.getValue("cvSourcing").toString();

					// Reference No
					if ("no".equalsIgnoreCase(sourcing)) {
						String referenceNumber = material.getValue("cvReferenceNo").toString();
						if (referenceNumber != null && !referenceNumber.toString().isEmpty()
								&& referenceNumber.matches("\\d+")) {

							// Pad reference number i.e. adding zeros if it is < 5 digits else doing nothing
							referenceNumber = padReferenceNumber(referenceNumber);
							// System.out.println("referenceNumber after padding :: " + referenceNumber);

							// cast Reference No to double
							double referenceNumberDouble = Double.parseDouble(referenceNumber);

							// Convert to long
							long referenceNumberLong = (long) referenceNumberDouble;

							long starting = 50000000L;
							long addition = starting + referenceNumberLong;
							// System.out.println("Adding : " + starting + " + " + referenceNumberLong + " =
							// " + addition);

							// Convert it to a string
							String additionString = Long.toString(addition);

							material.setValue("cvCodeSAP", additionString);

						}
					} else {
						// System.out.println("Soucing was - yes");
					}

				} else {
					// System.out.println("Material's Code SAP is within the range (51100000 -
					// 51999999) - NOT changing CodeSAP and Reference No.");
				}

			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}

	}

	// Method to pad reference number with leading zeros if necessary
	private static String padReferenceNumber(String referenceNumber) {
		// Check if the reference number is less than 5 digits
		if (referenceNumber.length() < 5) {
			// Calculate the number of zeros to add
			int zerosToAdd = 5 - referenceNumber.length();
			// Add leading zeros
			StringBuilder paddedReferenceNumber = new StringBuilder();
			for (int i = 0; i < zerosToAdd; i++) {
				paddedReferenceNumber.append("0");
			}
			paddedReferenceNumber.append(referenceNumber);
			return paddedReferenceNumber.toString();
		} else {
			// If the reference number is already 5 digits or more, return it unchanged
			return referenceNumber;
		}
	}

	/**
	 * Condition 1 : Only for Fabric Materials
	 * 
	 * @param obj
	 * @throws Exception
	 */
	public static void createMaterialCodeSAPValue(WTObject obj) throws Exception {

		String result = "";

		LCSMaterial material = (LCSMaterial) (obj);
		
		
		if (MethodContext.getContext().containsKey("RUNUTILITY")) {
			System.out.println("Not running the plugin - createMaterialCodeSAPValue. ");
			return;
		}

		// Condition 1
		if (material.getFlexType().getFullNameDisplay().contains("Apparel\\Fabric")) {

			String nextValueCodeSAP = PersistenceHelper.manager
					.getNextSequence(com.lcs.wc.sequences.FlexSequence25.class);
			//System.out.println("getNextSequence is : " + nextValueCodeSAP);

			long firstSAPValue = 51100000;
			long lastSAPValue = 59999999;

			// Convert the value to double first
			double nextValueDouble = Double.parseDouble(nextValueCodeSAP);

			// Convert double to long
			long nextValueLong = (long) nextValueDouble;

			// next value is +1 thus reduce one in the next value
			long minusOne = nextValueLong - 1;
			long resultValue = firstSAPValue + minusOne;

			result = Long.toString(resultValue);
			//System.out.println("Setting the Code SAP result : " + result);

			// If the SAP value goes out of range then throw error
			if (resultValue > lastSAPValue) {
				System.out.println("Result exceeds the acceptable range of 51100000 to 59999999 :: i.e " + resultValue);
				// System.out.println("SSP WITH THE METHOD NAME - createMaterialCodeSAPValue -
				// IS WORKING HERE THAT IS THROWING THE ERROR");
				// YOU CAN MODIFY THE RANGE IN ANY FUTURE REQUIREMENT
				throw new LCSException("Result exceeds the acceptable range. Please contact system administrator");
			} else {
				// if here it means the value is within the range
				material.setValue("cvCodeSAP", result);
			}

			// Condition 3
			// REFERENCE NUMBER = LAST 7 DIGITS OF CODE SAP
			// Thus REFERENCE Number = cvCodeSAP except first digit

			material.setValue("cvReferenceNo", result.substring(1));
			// System.out.println("Value set for reference number..");
		}
	}
}
