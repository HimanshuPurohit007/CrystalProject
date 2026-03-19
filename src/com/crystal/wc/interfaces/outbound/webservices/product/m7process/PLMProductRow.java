/**
 * PLMProductRow.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.crystal.wc.interfaces.outbound.webservices.product.m7process;

public class PLMProductRow implements java.io.Serializable {
	/* Consecutivo */
	private java.lang.String keywords;

	/* Texto breve del material */
	private java.lang.String styleName;

	/* Clientes asociados */
	private com.crystal.wc.interfaces.outbound.webservices.product.m7process.PLMProductRowClientes[] clientes;

	private com.crystal.wc.interfaces.outbound.webservices.product.m7process.PLMProductRowColors[] colors;

	public PLMProductRow() {
	}

	public PLMProductRow(

			java.lang.String keywords,
			java.lang.String styleName,

			com.crystal.wc.interfaces.outbound.webservices.product.m7process.PLMProductRowClientes[] clientes,
			com.crystal.wc.interfaces.outbound.webservices.product.m7process.PLMProductRowColors[] colors) {

		this.keywords = keywords;
		this.styleName = styleName;

	}

	public java.lang.String getKeywords() {
		return keywords;
	}

	
	public void setKeywords(java.lang.String keywords) {
		this.keywords = keywords;
	}

	public java.lang.String getStyleName() {
		return styleName;
	}

	
	public void setStyleName(java.lang.String styleName) {
		this.styleName = styleName;
	}

	private java.lang.Object __equalsCalc = null;

	public synchronized boolean equals(java.lang.Object obj) {
		if (!(obj instanceof PLMProductRow))
			return false;
		PLMProductRow other = (PLMProductRow) obj;
		if (obj == null)
			return false;
		if (this == obj)
			return true;
		if (__equalsCalc != null) {
			return (__equalsCalc == obj);
		}
		__equalsCalc = obj;
		boolean _equals;
		_equals = true && ((this.keywords == null && other.getKeywords() == null)
				|| (this.keywords != null && this.keywords.equals(other.getKeywords()))) &&

				((this.styleName == null && other.getStyleName() == null)
						|| (this.styleName != null && this.styleName.equals(other.getStyleName())));

		return _equals;
	}

	private boolean __hashCodeCalc = false;

	public synchronized int hashCode() {
		if (__hashCodeCalc) {
			return 0;
		}
		__hashCodeCalc = true;
		int _hashCode = 1;
		if (getKeywords() != null) {
			_hashCode += getKeywords().hashCode();
		}

		if (getStyleName() != null) {
			_hashCode += getStyleName().hashCode();
		}

		return _hashCode;
	}

	// Type metadata
	private static org.apache.axis.description.TypeDesc typeDesc = new org.apache.axis.description.TypeDesc(
			PLMProductRow.class, true);

	static {
		typeDesc.setXmlType(new javax.xml.namespace.QName("urn:crystal:flexplm:maestros", ">PLMProduct>row"));

		org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();

		elemField.setFieldName("getKeywords");
		elemField.setXmlName(new javax.xml.namespace.QName("", "Keywords"));
		elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
		elemField.setMinOccurs(0);
		elemField.setNillable(false);
		typeDesc.addFieldDesc(elemField);

		elemField = new org.apache.axis.description.ElementDesc();
		elemField.setFieldName("styleName");
		elemField.setXmlName(new javax.xml.namespace.QName("", "StyleName"));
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
	public static org.apache.axis.encoding.Serializer getSerializer(java.lang.String mechType,
			java.lang.Class _javaType, javax.xml.namespace.QName _xmlType) {
		return new org.apache.axis.encoding.ser.BeanSerializer(_javaType, _xmlType, typeDesc);
	}

	/**
	 * Get Custom Deserializer
	 */
	public static org.apache.axis.encoding.Deserializer getDeserializer(java.lang.String mechType,
			java.lang.Class _javaType, javax.xml.namespace.QName _xmlType) {
		return new org.apache.axis.encoding.ser.BeanDeserializer(_javaType, _xmlType, typeDesc);
	}

}
