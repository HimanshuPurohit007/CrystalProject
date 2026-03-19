/**
 * PLMBOMProductBom.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.crystal.wc.interfaces.outbound.webservices.flexbom;

public class PLMBOMProductBom  implements java.io.Serializable {
    private java.lang.String BOMSequence;

    private java.lang.String BOMStaus;
	
	private java.lang.String PrefDestination;

    private java.lang.String BOMType;

    private java.lang.String comments;

    private com.crystal.wc.interfaces.outbound.webservices.flexbom.PLMBOMProductBomComponents[] components;

    public PLMBOMProductBom() {
    }

    public PLMBOMProductBom(
           java.lang.String BOMSequence,
           java.lang.String BOMStaus,
		   java.lang.String PrefDestination,
           java.lang.String BOMType,
           java.lang.String comments,
           com.crystal.wc.interfaces.outbound.webservices.flexbom.PLMBOMProductBomComponents[] components) {
           this.BOMSequence = BOMSequence;
           this.BOMStaus = BOMStaus;
		   this.PrefDestination = PrefDestination;
           this.BOMType = BOMType;
           this.comments = comments;
           this.components = components;
    }


    /**
     * Gets the BOMSequence value for this PLMBOMProductBom.
     * 
     * @return BOMSequence
     */
    public java.lang.String getBOMSequence() {
        return BOMSequence;
    }


    /**
     * Sets the BOMSequence value for this PLMBOMProductBom.
     * 
     * @param BOMSequence
     */
    public void setBOMSequence(java.lang.String BOMSequence) {
        this.BOMSequence = BOMSequence;
    }


    /**
     * Gets the BOMStaus value for this PLMBOMProductBom.
     * 
     * @return BOMStaus
     */
    public java.lang.String getBOMStaus() {
        return BOMStaus;
    }


    /**
     * Sets the BOMStaus value for this PLMBOMProductBom.
     * 
     * @param BOMStaus
     */
    public void setBOMStaus(java.lang.String BOMStaus) {
        this.BOMStaus = BOMStaus;
    }

/**
     * Gets the PrefDestination value for this PLMBOMProductBom.
     * 
     * @return PrefDestination
     */
    public java.lang.String getPrefDestination() {
        return PrefDestination;
    }


    /**
     * Sets the PrefDestination value for this PLMBOMProductBom.
     * 
     * @param PrefDestination
     */
    public void setPrefDestination(java.lang.String PrefDestination) {
        this.PrefDestination = PrefDestination;
    }

    /**
     * Gets the BOMType value for this PLMBOMProductBom.
     * 
     * @return BOMType
     */
    public java.lang.String getBOMType() {
        return BOMType;
    }


    /**
     * Sets the BOMType value for this PLMBOMProductBom.
     * 
     * @param BOMType
     */
    public void setBOMType(java.lang.String BOMType) {
        this.BOMType = BOMType;
    }


    /**
     * Gets the comments value for this PLMBOMProductBom.
     * 
     * @return comments
     */
    public java.lang.String getComments() {
        return comments;
    }


    /**
     * Sets the comments value for this PLMBOMProductBom.
     * 
     * @param comments
     */
    public void setComments(java.lang.String comments) {
        this.comments = comments;
    }


    /**
     * Gets the components value for this PLMBOMProductBom.
     * 
     * @return components
     */
    public com.crystal.wc.interfaces.outbound.webservices.flexbom.PLMBOMProductBomComponents[] getComponents() {
        return components;
    }


    /**
     * Sets the components value for this PLMBOMProductBom.
     * 
     * @param components
     */
    public void setComponents(com.crystal.wc.interfaces.outbound.webservices.flexbom.PLMBOMProductBomComponents[] components) {
        this.components = components;
    }

    public com.crystal.wc.interfaces.outbound.webservices.flexbom.PLMBOMProductBomComponents getComponents(int i) {
        return this.components[i];
    }

    public void setComponents(int i, com.crystal.wc.interfaces.outbound.webservices.flexbom.PLMBOMProductBomComponents _value) {
        this.components[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof PLMBOMProductBom)) return false;
        PLMBOMProductBom other = (PLMBOMProductBom) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.BOMSequence==null && other.getBOMSequence()==null) || 
             (this.BOMSequence!=null &&
              this.BOMSequence.equals(other.getBOMSequence()))) &&
            ((this.BOMStaus==null && other.getBOMStaus()==null) || 
             (this.BOMStaus!=null &&
              this.BOMStaus.equals(other.getBOMStaus()))) &&
			((this.PrefDestination==null && other.getPrefDestination()==null) || 
             (this.PrefDestination!=null &&
              this.PrefDestination.equals(other.getPrefDestination()))) &&
            ((this.BOMType==null && other.getBOMType()==null) || 
             (this.BOMType!=null &&
              this.BOMType.equals(other.getBOMType()))) &&
            ((this.comments==null && other.getComments()==null) || 
             (this.comments!=null &&
              this.comments.equals(other.getComments()))) &&
            ((this.components==null && other.getComponents()==null) || 
             (this.components!=null &&
              java.util.Arrays.equals(this.components, other.getComponents())));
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
        if (getBOMSequence() != null) {
            _hashCode += getBOMSequence().hashCode();
        }
        if (getBOMStaus() != null) {
            _hashCode += getBOMStaus().hashCode();
        }
		if (getPrefDestination() != null) {
            _hashCode += getPrefDestination().hashCode();
        }
        if (getBOMType() != null) {
            _hashCode += getBOMType().hashCode();
        }
        if (getComments() != null) {
            _hashCode += getComments().hashCode();
        }
        if (getComponents() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getComponents());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getComponents(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(PLMBOMProductBom.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:crystal:flexplm:maestros", ">>PLMBOM>Product>Bom"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("BOMSequence");
        elemField.setXmlName(new javax.xml.namespace.QName("", "BOMSequence"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("BOMStaus");
        elemField.setXmlName(new javax.xml.namespace.QName("", "BOMStaus"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
		elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("prefDestination");
        elemField.setXmlName(new javax.xml.namespace.QName("", "PrefDestination"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("BOMType");
        elemField.setXmlName(new javax.xml.namespace.QName("", "BOMType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("comments");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Comments"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("components");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Components"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:crystal:flexplm:maestros", ">>>PLMBOM>Product>Bom>Components"));
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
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
