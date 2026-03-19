/**
 * PLMBOMProductBomComponents.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.crystal.wc.interfaces.outbound.webservices.flexbom;

public class PLMBOMProductBomComponents  implements java.io.Serializable {
    private java.math.BigInteger materialID;

    private java.lang.String colorCode;

    private java.lang.String size;

    private float consumption;

    private java.lang.String materialUOM;

    private java.lang.String placement;

    private java.lang.String fabricKnitCharacteristic;

    private java.lang.String fabricYarnQuality;

    private java.lang.String fabricFinishKnit;

    private java.lang.String fabricFinishWoven;

    private java.lang.String parts;
    
    /* Destination at BOM Level */
    private java.lang.String destination;
    
    /* Diameter at BOM Level */
    private java.lang.String Diameter;

    public PLMBOMProductBomComponents() {
    }

    public PLMBOMProductBomComponents(
           java.math.BigInteger materialID,
           java.lang.String colorCode,
           java.lang.String size,
           float consumption,
           java.lang.String materialUOM,
           java.lang.String placement,
           java.lang.String fabricKnitCharacteristic,
           java.lang.String fabricYarnQuality,
           java.lang.String fabricFinishKnit,
           java.lang.String fabricFinishWoven,
           java.lang.String parts,
           java.lang.String destination,
           java.lang.String Diameter) {
           this.materialID = materialID;
           this.colorCode = colorCode;
           this.size = size;
           this.consumption = consumption;
           this.materialUOM = materialUOM;
           this.placement = placement;
           this.fabricKnitCharacteristic = fabricKnitCharacteristic;
           this.fabricYarnQuality = fabricYarnQuality;
           this.fabricFinishKnit = fabricFinishKnit;
           this.fabricFinishWoven = fabricFinishWoven;
           this.parts = parts;
           this.destination = destination;
           this.Diameter = Diameter;
           
    }


    /**
     * Gets the materialID value for this PLMBOMProductBomComponents.
     * 
     * @return materialID
     */
    public java.math.BigInteger getMaterialID() {
        return materialID;
    }


    /**
     * Sets the materialID value for this PLMBOMProductBomComponents.
     * 
     * @param materialID
     */
    public void setMaterialID(java.math.BigInteger materialID) {
        this.materialID = materialID;
    }


    /**
     * Gets the colorCode value for this PLMBOMProductBomComponents.
     * 
     * @return colorCode
     */
    public java.lang.String getColorCode() {
        return colorCode;
    }


    /**
     * Sets the colorCode value for this PLMBOMProductBomComponents.
     * 
     * @param colorCode
     */
    public void setColorCode(java.lang.String colorCode) {
        this.colorCode = colorCode;
    }


    /**
     * Gets the size value for this PLMBOMProductBomComponents.
     * 
     * @return size
     */
    public java.lang.String getSize() {
        return size;
    }


    /**
     * Sets the size value for this PLMBOMProductBomComponents.
     * 
     * @param size
     */
    public void setSize(java.lang.String size) {
        this.size = size;
    }


    /**
     * Gets the consumption value for this PLMBOMProductBomComponents.
     * 
     * @return consumption
     */
    public float getConsumption() {
        return consumption;
    }


    /**
     * Sets the consumption value for this PLMBOMProductBomComponents.
     * 
     * @param consumption
     */
    public void setConsumption(float consumption) {
        this.consumption = consumption;
    }


    /**
     * Gets the materialUOM value for this PLMBOMProductBomComponents.
     * 
     * @return materialUOM
     */
    public java.lang.String getMaterialUOM() {
        return materialUOM;
    }


    /**
     * Sets the materialUOM value for this PLMBOMProductBomComponents.
     * 
     * @param materialUOM
     */
    public void setMaterialUOM(java.lang.String materialUOM) {
        this.materialUOM = materialUOM;
    }


    /**
     * Gets the placement value for this PLMBOMProductBomComponents.
     * 
     * @return placement
     */
    public java.lang.String getPlacement() {
        return placement;
    }


    /**
     * Sets the placement value for this PLMBOMProductBomComponents.
     * 
     * @param placement
     */
    public void setPlacement(java.lang.String placement) {
        this.placement = placement;
    }


    /**
     * Gets the fabricKnitCharacteristic value for this PLMBOMProductBomComponents.
     * 
     * @return fabricKnitCharacteristic
     */
    public java.lang.String getFabricKnitCharacteristic() {
        return fabricKnitCharacteristic;
    }


    /**
     * Sets the fabricKnitCharacteristic value for this PLMBOMProductBomComponents.
     * 
     * @param fabricKnitCharacteristic
     */
    public void setFabricKnitCharacteristic(java.lang.String fabricKnitCharacteristic) {
        this.fabricKnitCharacteristic = fabricKnitCharacteristic;
    }


    /**
     * Gets the fabricYarnQuality value for this PLMBOMProductBomComponents.
     * 
     * @return fabricYarnQuality
     */
    public java.lang.String getFabricYarnQuality() {
        return fabricYarnQuality;
    }


    /**
     * Sets the fabricYarnQuality value for this PLMBOMProductBomComponents.
     * 
     * @param fabricYarnQuality
     */
    public void setFabricYarnQuality(java.lang.String fabricYarnQuality) {
        this.fabricYarnQuality = fabricYarnQuality;
    }


    /**
     * Gets the fabricFinishKnit value for this PLMBOMProductBomComponents.
     * 
     * @return fabricFinishKnit
     */
    public java.lang.String getFabricFinishKnit() {
        return fabricFinishKnit;
    }


    /**
     * Sets the fabricFinishKnit value for this PLMBOMProductBomComponents.
     * 
     * @param fabricFinishKnit
     */
    public void setFabricFinishKnit(java.lang.String fabricFinishKnit) {
        this.fabricFinishKnit = fabricFinishKnit;
    }


    /**
     * Gets the fabricFinishWoven value for this PLMBOMProductBomComponents.
     * 
     * @return fabricFinishWoven
     */
    public java.lang.String getFabricFinishWoven() {
        return fabricFinishWoven;
    }


    /**
     * Sets the fabricFinishWoven value for this PLMBOMProductBomComponents.
     * 
     * @param fabricFinishWoven
     */
    public void setFabricFinishWoven(java.lang.String fabricFinishWoven) {
        this.fabricFinishWoven = fabricFinishWoven;
    }


    /**
     * Gets the parts value for this PLMBOMProductBomComponents.
     * 
     * @return parts
     */
    public java.lang.String getParts() {
        return parts;
    }


    /**
     * Sets the parts value for this PLMBOMProductBomComponents.
     * 
     * @param parts
     */
    public void setParts(java.lang.String parts) {
        this.parts = parts;
    }
    
    /**
     * Gets the Destination value for this PLMProductRow.
     * 
     * @return Destination  
     */
    public java.lang.String getDestination() {
        return destination;
    }
    
    
    /**
     * Sets the Destination value for this PLMProductRow.
     * 
     * @param Destination   
     */
    public void setDestination(java.lang.String destination) {
        this.destination = destination;
    }
    
    /**
     * Gets the Diameter value for this PLMProductRow.
     * 
     * @return Destination  
     */
    public java.lang.String getDiameter() {
        return Diameter;
    }
    
    
    /**
     * Sets the Diameter value for this PLMProductRow.
     * 
     * @param Destination   
     */
    public void setDiameter(java.lang.String Diameter) {
        this.Diameter = Diameter;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof PLMBOMProductBomComponents)) return false;
        PLMBOMProductBomComponents other = (PLMBOMProductBomComponents) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.materialID==null && other.getMaterialID()==null) || 
             (this.materialID!=null &&
              this.materialID.equals(other.getMaterialID()))) &&
            ((this.colorCode==null && other.getColorCode()==null) || 
             (this.colorCode!=null &&
              this.colorCode.equals(other.getColorCode()))) &&
            ((this.size==null && other.getSize()==null) || 
             (this.size!=null &&
              this.size.equals(other.getSize()))) &&
            this.consumption == other.getConsumption() &&
            ((this.materialUOM==null && other.getMaterialUOM()==null) || 
             (this.materialUOM!=null &&
              this.materialUOM.equals(other.getMaterialUOM()))) &&
            ((this.placement==null && other.getPlacement()==null) || 
             (this.placement!=null &&
              this.placement.equals(other.getPlacement()))) &&
            ((this.fabricKnitCharacteristic==null && other.getFabricKnitCharacteristic()==null) || 
             (this.fabricKnitCharacteristic!=null &&
              this.fabricKnitCharacteristic.equals(other.getFabricKnitCharacteristic()))) &&
            ((this.fabricYarnQuality==null && other.getFabricYarnQuality()==null) || 
             (this.fabricYarnQuality!=null &&
              this.fabricYarnQuality.equals(other.getFabricYarnQuality()))) &&
            ((this.fabricFinishKnit==null && other.getFabricFinishKnit()==null) || 
             (this.fabricFinishKnit!=null &&
              this.fabricFinishKnit.equals(other.getFabricFinishKnit()))) &&
            ((this.fabricFinishWoven==null && other.getFabricFinishWoven()==null) || 
             (this.fabricFinishWoven!=null &&
              this.fabricFinishWoven.equals(other.getFabricFinishWoven()))) &&
            ((this.destination==null && other.getDestination()==null) || 
             (this.destination!=null &&
              this.destination.equals(other.getDestination()))) &&
            ((this.Diameter==null && other.getDiameter()==null) || 
             (this.Diameter!=null &&
              this.Diameter.equals(other.getDiameter()))) &&
            ((this.parts==null && other.getParts()==null) || 
             (this.parts!=null &&
              this.parts.equals(other.getParts())));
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
        if (getMaterialID() != null) {
            _hashCode += getMaterialID().hashCode();
        }
        if (getColorCode() != null) {
            _hashCode += getColorCode().hashCode();
        }
        if (getSize() != null) {
            _hashCode += getSize().hashCode();
        }
        _hashCode += new Float(getConsumption()).hashCode();
        if (getMaterialUOM() != null) {
            _hashCode += getMaterialUOM().hashCode();
        }
        if (getPlacement() != null) {
            _hashCode += getPlacement().hashCode();
        }
        if (getFabricKnitCharacteristic() != null) {
            _hashCode += getFabricKnitCharacteristic().hashCode();
        }
        if (getFabricYarnQuality() != null) {
            _hashCode += getFabricYarnQuality().hashCode();
        }
        if (getFabricFinishKnit() != null) {
            _hashCode += getFabricFinishKnit().hashCode();
        }
        if (getFabricFinishWoven() != null) {
            _hashCode += getFabricFinishWoven().hashCode();
        }
        if (getParts() != null) {
            _hashCode += getParts().hashCode();
        }
        if (getDestination() != null) {
            _hashCode += getDestination().hashCode();
        }
        if (getDiameter() != null) {
            _hashCode += getDiameter().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(PLMBOMProductBomComponents.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:crystal:flexplm:maestros", ">>>PLMBOM>Product>Bom>Components"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("materialID");
        elemField.setXmlName(new javax.xml.namespace.QName("", "MaterialID"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("colorCode");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ColorCode"));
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
        elemField.setFieldName("consumption");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Consumption"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("materialUOM");
        elemField.setXmlName(new javax.xml.namespace.QName("", "MaterialUOM"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("placement");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Placement"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("fabricKnitCharacteristic");
        elemField.setXmlName(new javax.xml.namespace.QName("", "FabricKnitCharacteristic"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("fabricYarnQuality");
        elemField.setXmlName(new javax.xml.namespace.QName("", "FabricYarnQuality"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("fabricFinishKnit");
        elemField.setXmlName(new javax.xml.namespace.QName("", "FabricFinishKnit"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("fabricFinishWoven");
        elemField.setXmlName(new javax.xml.namespace.QName("", "FabricFinishWoven"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("parts");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Parts"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("destination");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Destination"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("diameter");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Diameter"));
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
