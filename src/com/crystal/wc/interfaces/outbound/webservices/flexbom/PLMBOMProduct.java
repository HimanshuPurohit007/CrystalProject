/**
 * PLMBOMProduct.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.crystal.wc.interfaces.outbound.webservices.flexbom;

public class PLMBOMProduct  implements java.io.Serializable {
    private java.lang.String transactionId;

    private java.lang.String eventType;

    private java.lang.String styleCode;

    private java.lang.String styleStatus;

    private java.math.BigInteger numberOfPieces;

    private java.lang.String productType;

    private java.lang.String sector;

    private java.lang.String isProductSet;

    private java.lang.String colorwayCode;

    private java.lang.String salesColorCode;

    private java.lang.String seasonName;

    private java.lang.String size;

    private com.crystal.wc.interfaces.outbound.webservices.flexbom.PLMBOMProductBom[] bom;

    public PLMBOMProduct() {
    }

    public PLMBOMProduct(
           java.lang.String transactionId,
           java.lang.String eventType,
           java.lang.String styleCode,
           java.lang.String styleStatus,
           java.math.BigInteger numberOfPieces,
           java.lang.String productType,
           java.lang.String sector,
           java.lang.String isProductSet,
           java.lang.String colorwayCode,
           java.lang.String salesColorCode,
           java.lang.String seasonName,
           java.lang.String size,
           com.crystal.wc.interfaces.outbound.webservices.flexbom.PLMBOMProductBom[] bom) {
           this.transactionId = transactionId;
           this.eventType = eventType;
           this.styleCode = styleCode;
           this.styleStatus = styleStatus;
           this.numberOfPieces = numberOfPieces;
           this.productType = productType;
           this.sector = sector;
           this.isProductSet = isProductSet;
           this.colorwayCode = colorwayCode;
           this.salesColorCode = salesColorCode;
           this.seasonName = seasonName;
           this.size = size;
           this.bom = bom;
    }


    /**
     * Gets the transactionId value for this PLMBOMProduct.
     * 
     * @return transactionId
     */
    public java.lang.String getTransactionId() {
        return transactionId;
    }


    /**
     * Sets the transactionId value for this PLMBOMProduct.
     * 
     * @param transactionId
     */
    public void setTransactionId(java.lang.String transactionId) {
        this.transactionId = transactionId;
    }


    /**
     * Gets the eventType value for this PLMBOMProduct.
     * 
     * @return eventType
     */
    public java.lang.String getEventType() {
        return eventType;
    }


    /**
     * Sets the eventType value for this PLMBOMProduct.
     * 
     * @param eventType
     */
    public void setEventType(java.lang.String eventType) {
        this.eventType = eventType;
    }


    /**
     * Gets the styleCode value for this PLMBOMProduct.
     * 
     * @return styleCode
     */
    public java.lang.String getStyleCode() {
        return styleCode;
    }


    /**
     * Sets the styleCode value for this PLMBOMProduct.
     * 
     * @param styleCode
     */
    public void setStyleCode(java.lang.String styleCode) {
        this.styleCode = styleCode;
    }


    /**
     * Gets the styleStatus value for this PLMBOMProduct.
     * 
     * @return styleStatus
     */
    public java.lang.String getStyleStatus() {
        return styleStatus;
    }


    /**
     * Sets the styleStatus value for this PLMBOMProduct.
     * 
     * @param styleStatus
     */
    public void setStyleStatus(java.lang.String styleStatus) {
        this.styleStatus = styleStatus;
    }


    /**
     * Gets the numberOfPieces value for this PLMBOMProduct.
     * 
     * @return numberOfPieces
     */
    public java.math.BigInteger getNumberOfPieces() {
        return numberOfPieces;
    }


    /**
     * Sets the numberOfPieces value for this PLMBOMProduct.
     * 
     * @param numberOfPieces
     */
    public void setNumberOfPieces(java.math.BigInteger numberOfPieces) {
        this.numberOfPieces = numberOfPieces;
    }


    /**
     * Gets the productType value for this PLMBOMProduct.
     * 
     * @return productType
     */
    public java.lang.String getProductType() {
        return productType;
    }


    /**
     * Sets the productType value for this PLMBOMProduct.
     * 
     * @param productType
     */
    public void setProductType(java.lang.String productType) {
        this.productType = productType;
    }


    /**
     * Gets the sector value for this PLMBOMProduct.
     * 
     * @return sector
     */
    public java.lang.String getSector() {
        return sector;
    }


    /**
     * Sets the sector value for this PLMBOMProduct.
     * 
     * @param sector
     */
    public void setSector(java.lang.String sector) {
        this.sector = sector;
    }


    /**
     * Gets the isProductSet value for this PLMBOMProduct.
     * 
     * @return isProductSet
     */
    public java.lang.String getIsProductSet() {
        return isProductSet;
    }


    /**
     * Sets the isProductSet value for this PLMBOMProduct.
     * 
     * @param isProductSet
     */
    public void setIsProductSet(java.lang.String isProductSet) {
        this.isProductSet = isProductSet;
    }


    /**
     * Gets the colorwayCode value for this PLMBOMProduct.
     * 
     * @return colorwayCode
     */
    public java.lang.String getColorwayCode() {
        return colorwayCode;
    }


    /**
     * Sets the colorwayCode value for this PLMBOMProduct.
     * 
     * @param colorwayCode
     */
    public void setColorwayCode(java.lang.String colorwayCode) {
        this.colorwayCode = colorwayCode;
    }


    /**
     * Gets the salesColorCode value for this PLMBOMProduct.
     * 
     * @return salesColorCode
     */
    public java.lang.String getSalesColorCode() {
        return salesColorCode;
    }


    /**
     * Sets the salesColorCode value for this PLMBOMProduct.
     * 
     * @param salesColorCode
     */
    public void setSalesColorCode(java.lang.String salesColorCode) {
        this.salesColorCode = salesColorCode;
    }


    /**
     * Gets the seasonName value for this PLMBOMProduct.
     * 
     * @return seasonName
     */
    public java.lang.String getSeasonName() {
        return seasonName;
    }


    /**
     * Sets the seasonName value for this PLMBOMProduct.
     * 
     * @param seasonName
     */
    public void setSeasonName(java.lang.String seasonName) {
        this.seasonName = seasonName;
    }


    /**
     * Gets the size value for this PLMBOMProduct.
     * 
     * @return size
     */
    public java.lang.String getSize() {
        return size;
    }


    /**
     * Sets the size value for this PLMBOMProduct.
     * 
     * @param size
     */
    public void setSize(java.lang.String size) {
        this.size = size;
    }


    /**
     * Gets the bom value for this PLMBOMProduct.
     * 
     * @return bom
     */
    public com.crystal.wc.interfaces.outbound.webservices.flexbom.PLMBOMProductBom[] getBom() {
        return bom;
    }


    /**
     * Sets the bom value for this PLMBOMProduct.
     * 
     * @param bom
     */
    public void setBom(com.crystal.wc.interfaces.outbound.webservices.flexbom.PLMBOMProductBom[] bom) {
        this.bom = bom;
    }

    public com.crystal.wc.interfaces.outbound.webservices.flexbom.PLMBOMProductBom getBom(int i) {
        return this.bom[i];
    }

    public void setBom(int i, com.crystal.wc.interfaces.outbound.webservices.flexbom.PLMBOMProductBom _value) {
        this.bom[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof PLMBOMProduct)) return false;
        PLMBOMProduct other = (PLMBOMProduct) obj;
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
            ((this.styleCode==null && other.getStyleCode()==null) || 
             (this.styleCode!=null &&
              this.styleCode.equals(other.getStyleCode()))) &&
            ((this.styleStatus==null && other.getStyleStatus()==null) || 
             (this.styleStatus!=null &&
              this.styleStatus.equals(other.getStyleStatus()))) &&
            ((this.numberOfPieces==null && other.getNumberOfPieces()==null) || 
             (this.numberOfPieces!=null &&
              this.numberOfPieces.equals(other.getNumberOfPieces()))) &&
            ((this.productType==null && other.getProductType()==null) || 
             (this.productType!=null &&
              this.productType.equals(other.getProductType()))) &&
            ((this.sector==null && other.getSector()==null) || 
             (this.sector!=null &&
              this.sector.equals(other.getSector()))) &&
            ((this.isProductSet==null && other.getIsProductSet()==null) || 
             (this.isProductSet!=null &&
              this.isProductSet.equals(other.getIsProductSet()))) &&
            ((this.colorwayCode==null && other.getColorwayCode()==null) || 
             (this.colorwayCode!=null &&
              this.colorwayCode.equals(other.getColorwayCode()))) &&
            ((this.salesColorCode==null && other.getSalesColorCode()==null) || 
             (this.salesColorCode!=null &&
              this.salesColorCode.equals(other.getSalesColorCode()))) &&
            ((this.seasonName==null && other.getSeasonName()==null) || 
             (this.seasonName!=null &&
              this.seasonName.equals(other.getSeasonName()))) &&
            ((this.size==null && other.getSize()==null) || 
             (this.size!=null &&
              this.size.equals(other.getSize()))) &&
            ((this.bom==null && other.getBom()==null) || 
             (this.bom!=null &&
              java.util.Arrays.equals(this.bom, other.getBom())));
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
        if (getStyleCode() != null) {
            _hashCode += getStyleCode().hashCode();
        }
        if (getStyleStatus() != null) {
            _hashCode += getStyleStatus().hashCode();
        }
        if (getNumberOfPieces() != null) {
            _hashCode += getNumberOfPieces().hashCode();
        }
        if (getProductType() != null) {
            _hashCode += getProductType().hashCode();
        }
        if (getSector() != null) {
            _hashCode += getSector().hashCode();
        }
        if (getIsProductSet() != null) {
            _hashCode += getIsProductSet().hashCode();
        }
        if (getColorwayCode() != null) {
            _hashCode += getColorwayCode().hashCode();
        }
        if (getSalesColorCode() != null) {
            _hashCode += getSalesColorCode().hashCode();
        }
        if (getSeasonName() != null) {
            _hashCode += getSeasonName().hashCode();
        }
        if (getSize() != null) {
            _hashCode += getSize().hashCode();
        }
        if (getBom() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getBom());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getBom(), i);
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
        new org.apache.axis.description.TypeDesc(PLMBOMProduct.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:crystal:flexplm:maestros", ">PLMBOM>Product"));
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
        elemField.setFieldName("styleCode");
        elemField.setXmlName(new javax.xml.namespace.QName("", "StyleCode"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("styleStatus");
        elemField.setXmlName(new javax.xml.namespace.QName("", "StyleStatus"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("numberOfPieces");
        elemField.setXmlName(new javax.xml.namespace.QName("", "NumberOfPieces"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("productType");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ProductType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("sector");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Sector"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("isProductSet");
        elemField.setXmlName(new javax.xml.namespace.QName("", "IsProductSet"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("colorwayCode");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ColorwayCode"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("salesColorCode");
        elemField.setXmlName(new javax.xml.namespace.QName("", "SalesColorCode"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("seasonName");
        elemField.setXmlName(new javax.xml.namespace.QName("", "SeasonName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("size");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Size"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bom");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Bom"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:crystal:flexplm:maestros", ">>PLMBOM>Product>Bom"));
        elemField.setMinOccurs(0);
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
