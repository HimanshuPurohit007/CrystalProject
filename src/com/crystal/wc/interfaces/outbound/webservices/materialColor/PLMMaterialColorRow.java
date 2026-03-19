/**
 * PLMMaterialColorRow.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.crystal.wc.interfaces.outbound.webservices.materialColor;

public class PLMMaterialColorRow  implements java.io.Serializable {
    private java.lang.String transactionId;

    private java.lang.String eventType;

    private java.lang.String materialType;

    private java.lang.String colorType;

    private java.lang.String materialID;

    private java.lang.String colorCode;

    private java.lang.String colorName;

    private java.lang.String materialStatus;

    private java.lang.String colorStatus;

    private java.lang.String materialSupplierColorRef;

    private java.lang.String supplierMaterialColorComments;

    private java.lang.Float colorSpecificPrice;

    private java.lang.String validfrom;

    private java.lang.String validto;

    private java.lang.String vendorID;
	
	private java.lang.String colorBrand;

    public PLMMaterialColorRow() {
    }

    public PLMMaterialColorRow(
           java.lang.String transactionId,
           java.lang.String eventType,
           java.lang.String materialType,
           java.lang.String colorType,
           java.lang.String materialID,
           java.lang.String colorCode,
           java.lang.String colorName,
           java.lang.String materialStatus,
           java.lang.String colorStatus,
           java.lang.String materialSupplierColorRef,
           java.lang.String supplierMaterialColorComments,
           java.lang.Float colorSpecificPrice,
           java.lang.String validfrom,
           java.lang.String validto,
           java.lang.String vendorID,
		   java.lang.String colorBrand) {
           this.transactionId = transactionId;
           this.eventType = eventType;
           this.materialType = materialType;
           this.colorType = colorType;
           this.materialID = materialID;
           this.colorCode = colorCode;
           this.colorName = colorName;
           this.materialStatus = materialStatus;
           this.colorStatus = colorStatus;
           this.materialSupplierColorRef = materialSupplierColorRef;
           this.supplierMaterialColorComments = supplierMaterialColorComments;
           this.colorSpecificPrice = colorSpecificPrice;
           this.validfrom = validfrom;
           this.validto = validto;
           this.vendorID = vendorID;
		    this.colorBrand = colorBrand;
    }


    /**
     * Gets the transactionId value for this PLMMaterialColorRow.
     * 
     * @return transactionId
     */
    public java.lang.String getTransactionId() {
        return transactionId;
    }


    /**
     * Sets the transactionId value for this PLMMaterialColorRow.
     * 
     * @param transactionId
     */
    public void setTransactionId(java.lang.String transactionId) {
        this.transactionId = transactionId;
    }


    /**
     * Gets the eventType value for this PLMMaterialColorRow.
     * 
     * @return eventType
     */
    public java.lang.String getEventType() {
        return eventType;
    }


    /**
     * Sets the eventType value for this PLMMaterialColorRow.
     * 
     * @param eventType
     */
    public void setEventType(java.lang.String eventType) {
        this.eventType = eventType;
    }


    /**
     * Gets the materialType value for this PLMMaterialColorRow.
     * 
     * @return materialType
     */
    public java.lang.String getMaterialType() {
        return materialType;
    }


    /**
     * Sets the materialType value for this PLMMaterialColorRow.
     * 
     * @param materialType
     */
    public void setMaterialType(java.lang.String materialType) {
        this.materialType = materialType;
    }


    /**
     * Gets the colorType value for this PLMMaterialColorRow.
     * 
     * @return colorType
     */
    public java.lang.String getColorType() {
        return colorType;
    }


    /**
     * Sets the colorType value for this PLMMaterialColorRow.
     * 
     * @param colorType
     */
    public void setColorType(java.lang.String colorType) {
        this.colorType = colorType;
    }


    /**
     * Gets the materialID value for this PLMMaterialColorRow.
     * 
     * @return materialID
     */
    public java.lang.String getMaterialID() {
        return materialID;
    }


    /**
     * Sets the materialID value for this PLMMaterialColorRow.
     * 
     * @param materialID
     */
    public void setMaterialID(java.lang.String materialID) {
        this.materialID = materialID;
    }


    /**
     * Gets the colorCode value for this PLMMaterialColorRow.
     * 
     * @return colorCode
     */
    public java.lang.String getColorCode() {
        return colorCode;
    }


    /**
     * Sets the colorCode value for this PLMMaterialColorRow.
     * 
     * @param colorCode
     */
    public void setColorCode(java.lang.String colorCode) {
        this.colorCode = colorCode;
    }


    /**
     * Gets the colorName value for this PLMMaterialColorRow.
     * 
     * @return colorName
     */
    public java.lang.String getColorName() {
        return colorName;
    }


    /**
     * Sets the colorName value for this PLMMaterialColorRow.
     * 
     * @param colorName
     */
    public void setColorName(java.lang.String colorName) {
        this.colorName = colorName;
    }


    /**
     * Gets the materialStatus value for this PLMMaterialColorRow.
     * 
     * @return materialStatus
     */
    public java.lang.String getMaterialStatus() {
        return materialStatus;
    }


    /**
     * Sets the materialStatus value for this PLMMaterialColorRow.
     * 
     * @param materialStatus
     */
    public void setMaterialStatus(java.lang.String materialStatus) {
        this.materialStatus = materialStatus;
    }


    /**
     * Gets the colorStatus value for this PLMMaterialColorRow.
     * 
     * @return colorStatus
     */
    public java.lang.String getColorStatus() {
        return colorStatus;
    }


    /**
     * Sets the colorStatus value for this PLMMaterialColorRow.
     * 
     * @param colorStatus
     */
    public void setColorStatus(java.lang.String colorStatus) {
        this.colorStatus = colorStatus;
    }

	/**
     * Gets the colorBrand value for this PLMMaterialColorRow.
     * 
     * @return colorBrand
     */
    public java.lang.String getColorBrand() {
        return colorBrand;
    }


    /**
     * Sets the colorBrand value for this PLMMaterialColorRow.
     * 
     * @param colorBrand
     */
    public void setColorBrand(java.lang.String colorBrand) {
        this.colorBrand = colorBrand;
    }

    /**
     * Gets the materialSupplierColorRef value for this PLMMaterialColorRow.
     * 
     * @return materialSupplierColorRef
     */
    public java.lang.String getMaterialSupplierColorRef() {
        return materialSupplierColorRef;
    }


    /**
     * Sets the materialSupplierColorRef value for this PLMMaterialColorRow.
     * 
     * @param materialSupplierColorRef
     */
    public void setMaterialSupplierColorRef(java.lang.String materialSupplierColorRef) {
        this.materialSupplierColorRef = materialSupplierColorRef;
    }


    /**
     * Gets the supplierMaterialColorComments value for this PLMMaterialColorRow.
     * 
     * @return supplierMaterialColorComments
     */
    public java.lang.String getSupplierMaterialColorComments() {
        return supplierMaterialColorComments;
    }


    /**
     * Sets the supplierMaterialColorComments value for this PLMMaterialColorRow.
     * 
     * @param supplierMaterialColorComments
     */
    public void setSupplierMaterialColorComments(java.lang.String supplierMaterialColorComments) {
        this.supplierMaterialColorComments = supplierMaterialColorComments;
    }


    /**
     * Gets the colorSpecificPrice value for this PLMMaterialColorRow.
     * 
     * @return colorSpecificPrice
     */
    public java.lang.Float getColorSpecificPrice() {
        return colorSpecificPrice;
    }


    /**
     * Sets the colorSpecificPrice value for this PLMMaterialColorRow.
     * 
     * @param colorSpecificPrice
     */
    public void setColorSpecificPrice(java.lang.Float colorSpecificPrice) {
        this.colorSpecificPrice = colorSpecificPrice;
    }


    /**
     * Gets the validfrom value for this PLMMaterialColorRow.
     * 
     * @return validfrom
     */
    public java.lang.String getValidfrom() {
        return validfrom;
    }


    /**
     * Sets the validfrom value for this PLMMaterialColorRow.
     * 
     * @param validfrom
     */
    public void setValidfrom(java.lang.String validfrom) {
        this.validfrom = validfrom;
    }


    /**
     * Gets the validto value for this PLMMaterialColorRow.
     * 
     * @return validto
     */
    public java.lang.String getValidto() {
        return validto;
    }


    /**
     * Sets the validto value for this PLMMaterialColorRow.
     * 
     * @param validto
     */
    public void setValidto(java.lang.String validto) {
        this.validto = validto;
    }


    /**
     * Gets the vendorID value for this PLMMaterialColorRow.
     * 
     * @return vendorID
     */
    public java.lang.String getVendorID() {
        return vendorID;
    }


    /**
     * Sets the vendorID value for this PLMMaterialColorRow.
     * 
     * @param vendorID
     */
    public void setVendorID(java.lang.String vendorID) {
        this.vendorID = vendorID;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof PLMMaterialColorRow)) return false;
        PLMMaterialColorRow other = (PLMMaterialColorRow) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.transactionId==null && other.getTransactionId()==null) || 
             (this.transactionId!=null &&
              this.transactionId.equals(other.getTransactionId()))) &&
            ((this.eventType==null && other.getEventType()==null) || 
             (this.eventType!=null &&
              this.eventType.equals(other.getEventType()))) &&
            ((this.materialType==null && other.getMaterialType()==null) || 
             (this.materialType!=null &&
              this.materialType.equals(other.getMaterialType()))) &&
            ((this.colorType==null && other.getColorType()==null) || 
             (this.colorType!=null &&
              this.colorType.equals(other.getColorType()))) &&
            ((this.materialID==null && other.getMaterialID()==null) || 
             (this.materialID!=null &&
              this.materialID.equals(other.getMaterialID()))) &&
            ((this.colorCode==null && other.getColorCode()==null) || 
             (this.colorCode!=null &&
              this.colorCode.equals(other.getColorCode()))) &&
            ((this.colorName==null && other.getColorName()==null) || 
             (this.colorName!=null &&
              this.colorName.equals(other.getColorName()))) &&
            ((this.materialStatus==null && other.getMaterialStatus()==null) || 
             (this.materialStatus!=null &&
              this.materialStatus.equals(other.getMaterialStatus()))) &&
            ((this.colorStatus==null && other.getColorStatus()==null) || 
             (this.colorStatus!=null &&
              this.colorStatus.equals(other.getColorStatus()))) &&
			  ((this.colorBrand==null && other.getColorBrand()==null) || 
             (this.colorBrand!=null &&
              this.colorBrand.equals(other.getColorBrand()))) &&
            ((this.materialSupplierColorRef==null && other.getMaterialSupplierColorRef()==null) || 
             (this.materialSupplierColorRef!=null &&
              this.materialSupplierColorRef.equals(other.getMaterialSupplierColorRef()))) &&
            ((this.supplierMaterialColorComments==null && other.getSupplierMaterialColorComments()==null) || 
             (this.supplierMaterialColorComments!=null &&
              this.supplierMaterialColorComments.equals(other.getSupplierMaterialColorComments()))) &&
            ((this.colorSpecificPrice==null && other.getColorSpecificPrice()==null) || 
             (this.colorSpecificPrice!=null &&
              this.colorSpecificPrice.equals(other.getColorSpecificPrice()))) &&
            ((this.validfrom==null && other.getValidfrom()==null) || 
             (this.validfrom!=null &&
              this.validfrom.equals(other.getValidfrom()))) &&
            ((this.validto==null && other.getValidto()==null) || 
             (this.validto!=null &&
              this.validto.equals(other.getValidto()))) &&
            ((this.vendorID==null && other.getVendorID()==null) || 
             (this.vendorID!=null &&
              this.vendorID.equals(other.getVendorID())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = 1;
        if (getTransactionId() != null) {
            _hashCode += getTransactionId().hashCode();
        }
        if (getEventType() != null) {
            _hashCode += getEventType().hashCode();
        }
        if (getMaterialType() != null) {
            _hashCode += getMaterialType().hashCode();
        }
        if (getColorType() != null) {
            _hashCode += getColorType().hashCode();
        }
        if (getMaterialID() != null) {
            _hashCode += getMaterialID().hashCode();
        }
        if (getColorCode() != null) {
            _hashCode += getColorCode().hashCode();
        }
        if (getColorName() != null) {
            _hashCode += getColorName().hashCode();
        }
        if (getMaterialStatus() != null) {
            _hashCode += getMaterialStatus().hashCode();
        }
        if (getColorStatus() != null) {
            _hashCode += getColorStatus().hashCode();
        }
		if (getColorBrand() != null) {
            _hashCode += getColorBrand().hashCode();
        }
        if (getMaterialSupplierColorRef() != null) {
            _hashCode += getMaterialSupplierColorRef().hashCode();
        }
        if (getSupplierMaterialColorComments() != null) {
            _hashCode += getSupplierMaterialColorComments().hashCode();
        }
        if (getColorSpecificPrice() != null) {
            _hashCode += getColorSpecificPrice().hashCode();
        }
        if (getValidfrom() != null) {
            _hashCode += getValidfrom().hashCode();
        }
        if (getValidto() != null) {
            _hashCode += getValidto().hashCode();
        }
        if (getVendorID() != null) {
            _hashCode += getVendorID().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(PLMMaterialColorRow.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:hilanet:mm:materiales:a_pdm", ">PLMMaterialColor>row"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transactionId");
        elemField.setXmlName(new javax.xml.namespace.QName("", "TransactionId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("eventType");
        elemField.setXmlName(new javax.xml.namespace.QName("", "EventType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("materialType");
        elemField.setXmlName(new javax.xml.namespace.QName("", "MaterialType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("colorType");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ColorType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("materialID");
        elemField.setXmlName(new javax.xml.namespace.QName("", "MaterialID"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("colorCode");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ColorCode"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("colorName");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ColorName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("materialStatus");
        elemField.setXmlName(new javax.xml.namespace.QName("", "MaterialStatus"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("colorStatus");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ColorStatus"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("materialSupplierColorRef");
        elemField.setXmlName(new javax.xml.namespace.QName("", "MaterialSupplierColorRef"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("supplierMaterialColorComments");
        elemField.setXmlName(new javax.xml.namespace.QName("", "SupplierMaterialColorComments"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("colorSpecificPrice");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ColorSpecificPrice"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("validfrom");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Validfrom"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("validto");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Validto"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("vendorID");
        elemField.setXmlName(new javax.xml.namespace.QName("", "VendorID"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
		elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("colorBrand");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Brand"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
    }

    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

    /**
     * Get Custom Serializer
     */
    public static org.apache.axis.encoding.Serializer getSerializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanSerializer(
            _javaType, _xmlType, typeDesc);
    }

    /**
     * Get Custom Deserializer
     */
    public static org.apache.axis.encoding.Deserializer getDeserializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanDeserializer(
            _javaType, _xmlType, typeDesc);
    }

}
