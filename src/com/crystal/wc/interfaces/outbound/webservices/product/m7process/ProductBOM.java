/**
 * ProductBOM.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.crystal.wc.interfaces.outbound.webservices.product.m7process;

import com.crystal.wc.interfaces.outbound.webservices.product.m7process.PLMProductRow;

/**
 * Productos & BOM FelxPLM
 */
public class ProductBOM  implements java.io.Serializable {
    private com.crystal.wc.interfaces.outbound.webservices.product.m7process.PLMProductRow[] product;

    private com.crystal.wc.interfaces.outbound.webservices.product.m7process.PLMBOMProduct[] BOM;

    public ProductBOM(PLMProductRow[] productColorDataBean) {
    }

    public ProductBOM(
           com.crystal.wc.interfaces.outbound.webservices.product.m7process.PLMProductRow[] product,
           com.crystal.wc.interfaces.outbound.webservices.product.m7process.PLMBOMProduct[] BOM) {
         
           this.product = product;
           this.BOM = BOM;
    }


    /**
     * Gets the product value for this ProductBOM.
     * 
     * @return product
     */
    public PLMProductRow[] getProduct() {
        return product;
    }


    /**
     * Sets the product value for this ProductBOM.
     * 
     * @param product
     */
    public void setProduct(com.crystal.wc.interfaces.outbound.webservices.product.m7process.PLMProductRow[] product) {
        this.product = product;
    }


    /**
     * Gets the BOM value for this ProductBOM.
     * 
     * @return BOM
     */
    public com.crystal.wc.interfaces.outbound.webservices.product.m7process.PLMBOMProduct[] getBOM() {
        return BOM;
    }


    /**
     * Sets the BOM value for this ProductBOM.
     * 
     * @param BOM
     */
    public void setBOM(com.crystal.wc.interfaces.outbound.webservices.product.m7process.PLMBOMProduct[] BOM) {
        this.BOM = BOM;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ProductBOM)) return false;
        ProductBOM other = (ProductBOM) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.product==null && other.getProduct()==null) || 
             (this.product!=null &&
              java.util.Arrays.equals(this.product, other.getProduct()))) &&
            ((this.BOM==null && other.getBOM()==null) || 
             (this.BOM!=null &&
              java.util.Arrays.equals(this.BOM, other.getBOM())));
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
        if (getProduct() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getProduct());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getProduct(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getBOM() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getBOM());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getBOM(), i);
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
        new org.apache.axis.description.TypeDesc(ProductBOM.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:crystal:flexplm:maestros", "ProductBOM"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("product");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Product"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:crystal:flexplm:maestros", ">PLMProduct>row"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("", "row"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("BOM");
        elemField.setXmlName(new javax.xml.namespace.QName("", "BOM"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:crystal:flexplm:maestros", ">PLMBOM>Product"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("", "Product"));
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
