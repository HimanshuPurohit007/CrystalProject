/**
 * PLMProductRowColors.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.crystal.wc.interfaces.outbound.webservices.flexbom;

public class PLMProductRowColors  implements java.io.Serializable {
    /* Colores asociados al material */
    private java.lang.String salesColorCode;

    /* Ciclo Color */
    private java.lang.String colorCycle;

    /* Talla */
    private java.lang.String salesSize;

    /* EAN (SKU) */
    private java.lang.String EAN;

    /* Instruccion de Cuidado */
    private java.lang.String careInstruction;

    /* Si es EAN Reutilizado */
    private java.lang.String reusable;

    /* Patron de diseño(Grp Materiles 3) */
    private java.lang.String patternType;

    /* Descripcion Ecommerce */
    private java.lang.String ecommerceDescription;

    /* Material Sostenible */
    private java.lang.String sustainable;

    public PLMProductRowColors() {
    }

    public PLMProductRowColors(
           java.lang.String salesColorCode,
           java.lang.String colorCycle,
           java.lang.String salesSize,
           java.lang.String EAN,
           java.lang.String careInstruction,
           java.lang.String reusable,
           java.lang.String patternType,
           java.lang.String ecommerceDescription,
           java.lang.String sustainable) {
           this.salesColorCode = salesColorCode;
           this.colorCycle = colorCycle;
           this.salesSize = salesSize;
           this.EAN = EAN;
           this.careInstruction = careInstruction;
           this.reusable = reusable;
           this.patternType = patternType;
           this.ecommerceDescription = ecommerceDescription;
           this.sustainable = sustainable;
    }


    /**
     * Gets the salesColorCode value for this PLMProductRowColors.
     * 
     * @return salesColorCode   * Colores asociados al material
     */
    public java.lang.String getSalesColorCode() {
        return salesColorCode;
    }


    /**
     * Sets the salesColorCode value for this PLMProductRowColors.
     * 
     * @param salesColorCode   * Colores asociados al material
     */
    public void setSalesColorCode(java.lang.String salesColorCode) {
        this.salesColorCode = salesColorCode;
    }


    /**
     * Gets the colorCycle value for this PLMProductRowColors.
     * 
     * @return colorCycle   * Ciclo Color
     */
    public java.lang.String getColorCycle() {
        return colorCycle;
    }


    /**
     * Sets the colorCycle value for this PLMProductRowColors.
     * 
     * @param colorCycle   * Ciclo Color
     */
    public void setColorCycle(java.lang.String colorCycle) {
        this.colorCycle = colorCycle;
    }


    /**
     * Gets the salesSize value for this PLMProductRowColors.
     * 
     * @return salesSize   * Talla
     */
    public java.lang.String getSalesSize() {
        return salesSize;
    }


    /**
     * Sets the salesSize value for this PLMProductRowColors.
     * 
     * @param salesSize   * Talla
     */
    public void setSalesSize(java.lang.String salesSize) {
        this.salesSize = salesSize;
    }


    /**
     * Gets the EAN value for this PLMProductRowColors.
     * 
     * @return EAN   * EAN (SKU)
     */
    public java.lang.String getEAN() {
        return EAN;
    }


    /**
     * Sets the EAN value for this PLMProductRowColors.
     * 
     * @param EAN   * EAN (SKU)
     */
    public void setEAN(java.lang.String EAN) {
        this.EAN = EAN;
    }


    /**
     * Gets the careInstruction value for this PLMProductRowColors.
     * 
     * @return careInstruction   * Instruccion de Cuidado
     */
    public java.lang.String getCareInstruction() {
        return careInstruction;
    }


    /**
     * Sets the careInstruction value for this PLMProductRowColors.
     * 
     * @param careInstruction   * Instruccion de Cuidado
     */
    public void setCareInstruction(java.lang.String careInstruction) {
        this.careInstruction = careInstruction;
    }


    /**
     * Gets the reusable value for this PLMProductRowColors.
     * 
     * @return reusable   * Si es EAN Reutilizado
     */
    public java.lang.String getReusable() {
        return reusable;
    }


    /**
     * Sets the reusable value for this PLMProductRowColors.
     * 
     * @param reusable   * Si es EAN Reutilizado
     */
    public void setReusable(java.lang.String reusable) {
        this.reusable = reusable;
    }


    /**
     * Gets the patternType value for this PLMProductRowColors.
     * 
     * @return patternType   * Patron de diseño(Grp Materiles 3)
     */
    public java.lang.String getPatternType() {
        return patternType;
    }


    /**
     * Sets the patternType value for this PLMProductRowColors.
     * 
     * @param patternType   * Patron de diseño(Grp Materiles 3)
     */
    public void setPatternType(java.lang.String patternType) {
        this.patternType = patternType;
    }


    /**
     * Gets the ecommerceDescription value for this PLMProductRowColors.
     * 
     * @return ecommerceDescription   * Descripcion Ecommerce
     */
    public java.lang.String getEcommerceDescription() {
        return ecommerceDescription;
    }


    /**
     * Sets the ecommerceDescription value for this PLMProductRowColors.
     * 
     * @param ecommerceDescription   * Descripcion Ecommerce
     */
    public void setEcommerceDescription(java.lang.String ecommerceDescription) {
        this.ecommerceDescription = ecommerceDescription;
    }


    /**
     * Gets the sustainable value for this PLMProductRowColors.
     * 
     * @return sustainable   * Material Sostenible
     */
    public java.lang.String getSustainable() {
        return sustainable;
    }


    /**
     * Sets the sustainable value for this PLMProductRowColors.
     * 
     * @param sustainable   * Material Sostenible
     */
    public void setSustainable(java.lang.String sustainable) {
        this.sustainable = sustainable;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof PLMProductRowColors)) return false;
        PLMProductRowColors other = (PLMProductRowColors) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.salesColorCode==null && other.getSalesColorCode()==null) || 
             (this.salesColorCode!=null &&
              this.salesColorCode.equals(other.getSalesColorCode()))) &&
            ((this.colorCycle==null && other.getColorCycle()==null) || 
             (this.colorCycle!=null &&
              this.colorCycle.equals(other.getColorCycle()))) &&
            ((this.salesSize==null && other.getSalesSize()==null) || 
             (this.salesSize!=null &&
              this.salesSize.equals(other.getSalesSize()))) &&
            ((this.EAN==null && other.getEAN()==null) || 
             (this.EAN!=null &&
              this.EAN.equals(other.getEAN()))) &&
            ((this.careInstruction==null && other.getCareInstruction()==null) || 
             (this.careInstruction!=null &&
              this.careInstruction.equals(other.getCareInstruction()))) &&
            ((this.reusable==null && other.getReusable()==null) || 
             (this.reusable!=null &&
              this.reusable.equals(other.getReusable()))) &&
            ((this.patternType==null && other.getPatternType()==null) || 
             (this.patternType!=null &&
              this.patternType.equals(other.getPatternType()))) &&
            ((this.ecommerceDescription==null && other.getEcommerceDescription()==null) || 
             (this.ecommerceDescription!=null &&
              this.ecommerceDescription.equals(other.getEcommerceDescription()))) &&
            ((this.sustainable==null && other.getSustainable()==null) || 
             (this.sustainable!=null &&
              this.sustainable.equals(other.getSustainable())));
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
        if (getSalesColorCode() != null) {
            _hashCode += getSalesColorCode().hashCode();
        }
        if (getColorCycle() != null) {
            _hashCode += getColorCycle().hashCode();
        }
        if (getSalesSize() != null) {
            _hashCode += getSalesSize().hashCode();
        }
        if (getEAN() != null) {
            _hashCode += getEAN().hashCode();
        }
        if (getCareInstruction() != null) {
            _hashCode += getCareInstruction().hashCode();
        }
        if (getReusable() != null) {
            _hashCode += getReusable().hashCode();
        }
        if (getPatternType() != null) {
            _hashCode += getPatternType().hashCode();
        }
        if (getEcommerceDescription() != null) {
            _hashCode += getEcommerceDescription().hashCode();
        }
        if (getSustainable() != null) {
            _hashCode += getSustainable().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(PLMProductRowColors.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:crystal:flexplm:maestros", ">>PLMProduct>row>Colors"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("salesColorCode");
        elemField.setXmlName(new javax.xml.namespace.QName("", "SalesColorCode"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("colorCycle");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ColorCycle"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("salesSize");
        elemField.setXmlName(new javax.xml.namespace.QName("", "SalesSize"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("EAN");
        elemField.setXmlName(new javax.xml.namespace.QName("", "EAN"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("careInstruction");
        elemField.setXmlName(new javax.xml.namespace.QName("", "CareInstruction"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("reusable");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Reusable"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("patternType");
        elemField.setXmlName(new javax.xml.namespace.QName("", "PatternType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ecommerceDescription");
        elemField.setXmlName(new javax.xml.namespace.QName("", "EcommerceDescription"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("sustainable");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Sustainable"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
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
