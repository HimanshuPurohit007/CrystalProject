/**
 * PLMMaterialRowRegInfo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.crystal.wc.interfaces.outbound.webservices.PLMmaterialS4;

public class PLMMaterialRowRegInfo  implements java.io.Serializable {
    private java.lang.String vendorId;

    private java.lang.String centro;

    private java.lang.String feValidezDE;

    private java.lang.String price;

    private java.lang.String moneda;

    private java.lang.String cantidadBase;

    private java.lang.String tipoCompra;

    private java.lang.String tipoFechaPrecio;

    private java.lang.String cantidadEscala;

    private java.lang.String precioEscala;

    public PLMMaterialRowRegInfo() {
    }

    public PLMMaterialRowRegInfo(
           java.lang.String vendorId,
           java.lang.String centro,
           java.lang.String feValidezDE,
           java.lang.String price,
           java.lang.String moneda,
           java.lang.String cantidadBase,
           java.lang.String tipoCompra,
           java.lang.String tipoFechaPrecio,
           java.lang.String cantidadEscala,
           java.lang.String precioEscala) {
           this.vendorId = vendorId;
           this.centro = centro;
           this.feValidezDE = feValidezDE;
           this.price = price;
           this.moneda = moneda;
           this.cantidadBase = cantidadBase;
           this.tipoCompra = tipoCompra;
           this.tipoFechaPrecio = tipoFechaPrecio;
           this.cantidadEscala = cantidadEscala;
           this.precioEscala = precioEscala;
    }


    /**
     * Gets the vendorId value for this PLMMaterialRowRegInfo.
     * 
     * @return vendorId
     */
    public java.lang.String getVendorId() {
        return vendorId;
    }


    /**
     * Sets the vendorId value for this PLMMaterialRowRegInfo.
     * 
     * @param vendorId
     */
    public void setVendorId(java.lang.String vendorId) {
        this.vendorId = vendorId;
    }


    /**
     * Gets the centro value for this PLMMaterialRowRegInfo.
     * 
     * @return centro
     */
    public java.lang.String getCentro() {
        return centro;
    }


    /**
     * Sets the centro value for this PLMMaterialRowRegInfo.
     * 
     * @param centro
     */
    public void setCentro(java.lang.String centro) {
        this.centro = centro;
    }


    /**
     * Gets the feValidezDE value for this PLMMaterialRowRegInfo.
     * 
     * @return feValidezDE
     */
    public java.lang.String getFeValidezDE() {
        return feValidezDE;
    }


    /**
     * Sets the feValidezDE value for this PLMMaterialRowRegInfo.
     * 
     * @param feValidezDE
     */
    public void setFeValidezDE(java.lang.String feValidezDE) {
        this.feValidezDE = feValidezDE;
    }


    /**
     * Gets the price value for this PLMMaterialRowRegInfo.
     * 
     * @return price
     */
    public java.lang.String getPrice() {
        return price;
    }


    /**
     * Sets the price value for this PLMMaterialRowRegInfo.
     * 
     * @param price
     */
    public void setPrice(java.lang.String price) {
        this.price = price;
    }


    /**
     * Gets the moneda value for this PLMMaterialRowRegInfo.
     * 
     * @return moneda
     */
    public java.lang.String getMoneda() {
        return moneda;
    }


    /**
     * Sets the moneda value for this PLMMaterialRowRegInfo.
     * 
     * @param moneda
     */
    public void setMoneda(java.lang.String moneda) {
        this.moneda = moneda;
    }


    /**
     * Gets the cantidadBase value for this PLMMaterialRowRegInfo.
     * 
     * @return cantidadBase
     */
    public java.lang.String getCantidadBase() {
        return cantidadBase;
    }


    /**
     * Sets the cantidadBase value for this PLMMaterialRowRegInfo.
     * 
     * @param cantidadBase
     */
    public void setCantidadBase(java.lang.String cantidadBase) {
        this.cantidadBase = cantidadBase;
    }


    /**
     * Gets the tipoCompra value for this PLMMaterialRowRegInfo.
     * 
     * @return tipoCompra
     */
    public java.lang.String getTipoCompra() {
        return tipoCompra;
    }


    /**
     * Sets the tipoCompra value for this PLMMaterialRowRegInfo.
     * 
     * @param tipoCompra
     */
    public void setTipoCompra(java.lang.String tipoCompra) {
        this.tipoCompra = tipoCompra;
    }


    /**
     * Gets the tipoFechaPrecio value for this PLMMaterialRowRegInfo.
     * 
     * @return tipoFechaPrecio
     */
    public java.lang.String getTipoFechaPrecio() {
        return tipoFechaPrecio;
    }


    /**
     * Sets the tipoFechaPrecio value for this PLMMaterialRowRegInfo.
     * 
     * @param tipoFechaPrecio
     */
    public void setTipoFechaPrecio(java.lang.String tipoFechaPrecio) {
        this.tipoFechaPrecio = tipoFechaPrecio;
    }


    /**
     * Gets the cantidadEscala value for this PLMMaterialRowRegInfo.
     * 
     * @return cantidadEscala
     */
    public java.lang.String getCantidadEscala() {
        return cantidadEscala;
    }


    /**
     * Sets the cantidadEscala value for this PLMMaterialRowRegInfo.
     * 
     * @param cantidadEscala
     */
    public void setCantidadEscala(java.lang.String cantidadEscala) {
        this.cantidadEscala = cantidadEscala;
    }


    /**
     * Gets the precioEscala value for this PLMMaterialRowRegInfo.
     * 
     * @return precioEscala
     */
    public java.lang.String getPrecioEscala() {
        return precioEscala;
    }


    /**
     * Sets the precioEscala value for this PLMMaterialRowRegInfo.
     * 
     * @param precioEscala
     */
    public void setPrecioEscala(java.lang.String precioEscala) {
        this.precioEscala = precioEscala;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof PLMMaterialRowRegInfo)) return false;
        PLMMaterialRowRegInfo other = (PLMMaterialRowRegInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.vendorId==null && other.getVendorId()==null) || 
             (this.vendorId!=null &&
              this.vendorId.equals(other.getVendorId()))) &&
            ((this.centro==null && other.getCentro()==null) || 
             (this.centro!=null &&
              this.centro.equals(other.getCentro()))) &&
            ((this.feValidezDE==null && other.getFeValidezDE()==null) || 
             (this.feValidezDE!=null &&
              this.feValidezDE.equals(other.getFeValidezDE()))) &&
            ((this.price==null && other.getPrice()==null) || 
             (this.price!=null &&
              this.price.equals(other.getPrice()))) &&
            ((this.moneda==null && other.getMoneda()==null) || 
             (this.moneda!=null &&
              this.moneda.equals(other.getMoneda()))) &&
            ((this.cantidadBase==null && other.getCantidadBase()==null) || 
             (this.cantidadBase!=null &&
              this.cantidadBase.equals(other.getCantidadBase()))) &&
            ((this.tipoCompra==null && other.getTipoCompra()==null) || 
             (this.tipoCompra!=null &&
              this.tipoCompra.equals(other.getTipoCompra()))) &&
            ((this.tipoFechaPrecio==null && other.getTipoFechaPrecio()==null) || 
             (this.tipoFechaPrecio!=null &&
              this.tipoFechaPrecio.equals(other.getTipoFechaPrecio()))) &&
            ((this.cantidadEscala==null && other.getCantidadEscala()==null) || 
             (this.cantidadEscala!=null &&
              this.cantidadEscala.equals(other.getCantidadEscala()))) &&
            ((this.precioEscala==null && other.getPrecioEscala()==null) || 
             (this.precioEscala!=null &&
              this.precioEscala.equals(other.getPrecioEscala())));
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
        if (getVendorId() != null) {
            _hashCode += getVendorId().hashCode();
        }
        if (getCentro() != null) {
            _hashCode += getCentro().hashCode();
        }
        if (getFeValidezDE() != null) {
            _hashCode += getFeValidezDE().hashCode();
        }
        if (getPrice() != null) {
            _hashCode += getPrice().hashCode();
        }
        if (getMoneda() != null) {
            _hashCode += getMoneda().hashCode();
        }
        if (getCantidadBase() != null) {
            _hashCode += getCantidadBase().hashCode();
        }
        if (getTipoCompra() != null) {
            _hashCode += getTipoCompra().hashCode();
        }
        if (getTipoFechaPrecio() != null) {
            _hashCode += getTipoFechaPrecio().hashCode();
        }
        if (getCantidadEscala() != null) {
            _hashCode += getCantidadEscala().hashCode();
        }
        if (getPrecioEscala() != null) {
            _hashCode += getPrecioEscala().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(PLMMaterialRowRegInfo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:crystal:flexplm:maestros", ">>PLMMaterial>row>RegInfo"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("vendorId");
        elemField.setXmlName(new javax.xml.namespace.QName("", "VendorId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("centro");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Centro"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("feValidezDE");
        elemField.setXmlName(new javax.xml.namespace.QName("", "FeValidezDE"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("price");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Price"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("moneda");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Moneda"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cantidadBase");
        elemField.setXmlName(new javax.xml.namespace.QName("", "CantidadBase"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tipoCompra");
        elemField.setXmlName(new javax.xml.namespace.QName("", "TipoCompra"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tipoFechaPrecio");
        elemField.setXmlName(new javax.xml.namespace.QName("", "TipoFechaPrecio"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cantidadEscala");
        elemField.setXmlName(new javax.xml.namespace.QName("", "CantidadEscala"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("precioEscala");
        elemField.setXmlName(new javax.xml.namespace.QName("", "PrecioEscala"));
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
