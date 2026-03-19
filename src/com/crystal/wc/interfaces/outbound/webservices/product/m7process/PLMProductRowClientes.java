/**
 * PLMProductRowClientes.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.crystal.wc.interfaces.outbound.webservices.product.m7process;

public class PLMProductRowClientes  implements java.io.Serializable {
    /* Código del cliente */
    private java.lang.String co_cliente;

    /* Material del Clientes */
    private java.lang.String material_cli;

    public PLMProductRowClientes() {
    }

    public PLMProductRowClientes(
           java.lang.String co_cliente,
           java.lang.String material_cli) {
           this.co_cliente = co_cliente;
           this.material_cli = material_cli;
    }


    /**
     * Gets the co_cliente value for this PLMProductRowClientes.
     * 
     * @return co_cliente   * Código del cliente
     */
    public java.lang.String getCo_cliente() {
        return co_cliente;
    }


    /**
     * Sets the co_cliente value for this PLMProductRowClientes.
     * 
     * @param co_cliente   * Código del cliente
     */
    public void setCo_cliente(java.lang.String co_cliente) {
        this.co_cliente = co_cliente;
    }


    /**
     * Gets the material_cli value for this PLMProductRowClientes.
     * 
     * @return material_cli   * Material del Clientes
     */
    public java.lang.String getMaterial_cli() {
        return material_cli;
    }


    /**
     * Sets the material_cli value for this PLMProductRowClientes.
     * 
     * @param material_cli   * Material del Clientes
     */
    public void setMaterial_cli(java.lang.String material_cli) {
        this.material_cli = material_cli;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof PLMProductRowClientes)) return false;
        PLMProductRowClientes other = (PLMProductRowClientes) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.co_cliente==null && other.getCo_cliente()==null) || 
             (this.co_cliente!=null &&
              this.co_cliente.equals(other.getCo_cliente()))) &&
            ((this.material_cli==null && other.getMaterial_cli()==null) || 
             (this.material_cli!=null &&
              this.material_cli.equals(other.getMaterial_cli())));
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
        if (getCo_cliente() != null) {
            _hashCode += getCo_cliente().hashCode();
        }
        if (getMaterial_cli() != null) {
            _hashCode += getMaterial_cli().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(PLMProductRowClientes.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:crystal:flexplm:maestros", ">>PLMProduct>row>Clientes"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("co_cliente");
        elemField.setXmlName(new javax.xml.namespace.QName("", "co_cliente"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("material_cli");
        elemField.setXmlName(new javax.xml.namespace.QName("", "material_cli"));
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
