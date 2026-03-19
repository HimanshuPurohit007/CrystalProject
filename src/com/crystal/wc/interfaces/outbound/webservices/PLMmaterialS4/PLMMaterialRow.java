/**
 * PLMMaterialRow.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.crystal.wc.interfaces.outbound.webservices.PLMmaterialS4;

public class PLMMaterialRow  implements java.io.Serializable {
    private java.lang.String transactionId;

    private java.lang.String materialType;

    private java.lang.String eventType;

    private java.math.BigInteger materialID;

    private java.lang.String name;

    private java.lang.String status;
	
	private java.lang.String outSourced;

    private java.lang.String brand;

    private java.lang.String sourcing;

    private java.lang.String materialUOM;

    private java.lang.String productEndUse;

    private java.lang.String procurementUOM;

    private java.lang.String referencNo;

    private java.lang.String description;

    private java.lang.String materialSupplierRef;

    private java.lang.Float price;

    private java.lang.String type;

    private java.lang.String finish;

    private java.lang.String fiberContent;

    private java.lang.String structure;

    private java.lang.String yarn_Count_Size;

    private java.lang.String weight;

    private java.lang.String widthUOM;

    private java.lang.String weightUOM;

    private java.lang.String width;

    private java.lang.String knitCharacteristic;

    private java.lang.String knitSubtype;

    private java.lang.String walesxCoarseperinch;

    private java.lang.String shrinkage;

    private java.lang.String elongation;

    private java.lang.String diameter;
    
    private java.lang.String utilLote;
    
    private java.lang.String client;

    private java.lang.String warpxWeftCount;

    private java.lang.String picksCount;

    private java.lang.String thickness;

    private java.lang.String embossing;

    private java.lang.String origin;

    private java.lang.String content;

    private java.lang.String size;

    private java.lang.String subtype;

    private java.lang.String noofholes;

    private java.lang.String dimension;

    private java.lang.String threadType;

    private java.lang.String noofstitches;

    private java.lang.String threadContent;

    private java.lang.String comment;

    private java.lang.String warningInstructions;

    private java.lang.String referencenumber;

    private java.lang.String construction;

    private java.lang.String GSM;

    private java.lang.String yarnQuality;

    private java.lang.String yarnCount;

    private java.lang.String yarnType;

    private java.lang.String unitCount;

    private java.math.BigInteger TPI;

    private java.lang.String twist;

    private java.lang.String noofFilaments;

    private java.lang.String noofEnds;

    private java.lang.String vendorId;

    private java.lang.String yarnSubtype;

    private java.lang.String gauge;

    private java.lang.String centro;

    private java.lang.String productType;

    private java.lang.String productSubGroup;

    private java.lang.String articleGroup;

    private java.lang.String grupoMateriales3;

    private java.lang.String categoriaValoracion;

    private java.lang.String unidadAlternativa;

    private java.lang.String conversion;

    private java.lang.String textoPedido;

    private java.lang.String sistema_origen;

    private java.lang.String identificador_sp;

    private java.lang.String base;
    
    private java.lang.String convFactor;
    
    private java.lang.String unidadAlternativa2;

    private java.lang.String lines;

    private java.lang.String positions;

    private java.lang.String characteristic;

    private java.lang.String consumption;

    private java.lang.String length;

    private java.lang.String leadTime;

    /* Presentation */
    private java.lang.String presentation;

    /* Certification */
    private java.lang.String certification;
	
	/* PLANTPROCESS */
    private java.lang.String plantProcess;

    /* Elongation - L */
    private java.lang.String elongationL;

    /* Elongation - W */
    private java.lang.String elongationW;

    /* Shrinkage - L */
    private java.lang.String shrinkageL;

    /* Shrinkage - W */
    private java.lang.String shrinkageW;

    /* Fiber Type */
    private java.lang.String fiberType;

    /* Flat Knit Subtype */
    private java.lang.String flatKnitSubtype;

    /* Category */
    private java.lang.String category;

    /* Codigo Material SAP */
    private java.math.BigInteger codeSap;

    private com.crystal.wc.interfaces.outbound.webservices.PLMmaterialS4.PLMMaterialRowRegInfo[] regInfo;

    public PLMMaterialRow() {
    }

    public PLMMaterialRow(
           java.lang.String transactionId,
           java.lang.String materialType,
           java.lang.String eventType,
           java.math.BigInteger materialID,
           java.lang.String name,
           java.lang.String status,
		   java.lang.String outSourced,
           java.lang.String brand,
           java.lang.String sourcing,
           java.lang.String materialUOM,
           java.lang.String productEndUse,
           java.lang.String procurementUOM,
           java.lang.String referencNo,
           java.lang.String description,
           java.lang.String materialSupplierRef,
           java.lang.Float price,
           java.lang.String type,
           java.lang.String finish,
           java.lang.String fiberContent,
           java.lang.String structure,
           java.lang.String yarn_Count_Size,
           java.lang.String weight,
           java.lang.String widthUOM,
           java.lang.String weightUOM,
           java.lang.String width,
           java.lang.String knitCharacteristic,
           java.lang.String knitSubtype,
           java.lang.String walesxCoarseperinch,
           java.lang.String shrinkage,
           java.lang.String elongation,
           java.lang.String diameter,
           java.lang.String utilLote,
           java.lang.String client,
           java.lang.String warpxWeftCount,
           java.lang.String picksCount,
           java.lang.String thickness,
           java.lang.String embossing,
           java.lang.String origin,
           java.lang.String content,
           java.lang.String size,
           java.lang.String subtype,
           java.lang.String noofholes,
           java.lang.String dimension,
           java.lang.String threadType,
           java.lang.String noofstitches,
           java.lang.String threadContent,
           java.lang.String comment,
           java.lang.String warningInstructions,
           java.lang.String referencenumber,
           java.lang.String construction,
           java.lang.String GSM,
           java.lang.String yarnQuality,
           java.lang.String yarnCount,
           java.lang.String yarnType,
           java.lang.String unitCount,
           java.math.BigInteger TPI,
           java.lang.String twist,
           java.lang.String noofFilaments,
           java.lang.String noofEnds,
           java.lang.String vendorId,
           java.lang.String yarnSubtype,
           java.lang.String gauge,
           java.lang.String centro,
           java.lang.String productType,
           java.lang.String productSubGroup,
           java.lang.String articleGroup,
           java.lang.String grupoMateriales3,
           java.lang.String categoriaValoracion,
           java.lang.String unidadAlternativa,
           java.lang.String conversion,
           java.lang.String textoPedido,
           java.lang.String sistema_origen,
           java.lang.String identificador_sp,
           java.lang.String base,
           java.lang.String convFactor,
           java.lang.String unidadAlternativa2,
           java.lang.String lines,
           java.lang.String positions,
           java.lang.String characteristic,
           java.lang.String consumption,
           java.lang.String length,
           java.lang.String leadTime,
           java.lang.String presentation,
           java.lang.String certification,
		   java.lang.String plantProcess,
           java.lang.String elongationL,
           java.lang.String elongationW,
           java.lang.String shrinkageL,
           java.lang.String shrinkageW,
           java.lang.String fiberType,
           java.lang.String flatKnitSubtype,
           java.lang.String category,
           java.math.BigInteger codeSap,
           com.crystal.wc.interfaces.outbound.webservices.PLMmaterialS4.PLMMaterialRowRegInfo[] regInfo) {
           this.transactionId = transactionId;
           this.materialType = materialType;
           this.eventType = eventType;
           this.materialID = materialID;
           this.name = name;
           this.status = status;
		   this.outSourced = outSourced;
           this.brand = brand;
           this.sourcing = sourcing;
           this.materialUOM = materialUOM;
           this.productEndUse = productEndUse;
           this.procurementUOM = procurementUOM;
           this.referencNo = referencNo;
           this.description = description;
           this.materialSupplierRef = materialSupplierRef;
           this.price = price;
           this.type = type;
           this.finish = finish;
           this.fiberContent = fiberContent;
           this.structure = structure;
           this.yarn_Count_Size = yarn_Count_Size;
           this.weight = weight;
           this.widthUOM = widthUOM;
           this.weightUOM = weightUOM;
           this.width = width;
           this.knitCharacteristic = knitCharacteristic;
           this.knitSubtype = knitSubtype;
           this.walesxCoarseperinch = walesxCoarseperinch;
           this.shrinkage = shrinkage;
           this.elongation = elongation;
           this.diameter = diameter;
           this.utilLote = utilLote;
           this.client = client;
           this.warpxWeftCount = warpxWeftCount;
           this.picksCount = picksCount;
           this.thickness = thickness;
           this.embossing = embossing;
           this.origin = origin;
           this.content = content;
           this.size = size;
           this.subtype = subtype;
           this.noofholes = noofholes;
           this.dimension = dimension;
           this.threadType = threadType;
           this.noofstitches = noofstitches;
           this.threadContent = threadContent;
           this.comment = comment;
           this.warningInstructions = warningInstructions;
           this.referencenumber = referencenumber;
           this.construction = construction;
           this.GSM = GSM;
           this.yarnQuality = yarnQuality;
           this.yarnCount = yarnCount;
           this.yarnType = yarnType;
           this.unitCount = unitCount;
           this.TPI = TPI;
           this.twist = twist;
           this.noofFilaments = noofFilaments;
           this.noofEnds = noofEnds;
           this.vendorId = vendorId;
           this.yarnSubtype = yarnSubtype;
           this.gauge = gauge;
           this.centro = centro;
           this.productType = productType;
           this.productSubGroup = productSubGroup;
           this.articleGroup = articleGroup;
           this.grupoMateriales3 = grupoMateriales3;
           this.categoriaValoracion = categoriaValoracion;
           this.unidadAlternativa = unidadAlternativa;
           this.conversion = conversion;
           this.textoPedido = textoPedido;
           this.sistema_origen = sistema_origen;
           this.identificador_sp = identificador_sp;
           this.base = base;
           this.convFactor = convFactor;
           this.unidadAlternativa2 = unidadAlternativa2;
           this.lines = lines;
           this.positions = positions;
           this.characteristic = characteristic;
           this.consumption = consumption;
           this.length = length;
           this.leadTime = leadTime;
           this.presentation = presentation;
           this.certification = certification;
		   this.plantProcess = plantProcess;
           this.elongationL = elongationL;
           this.elongationW = elongationW;
           this.shrinkageL = shrinkageL;
           this.shrinkageW = shrinkageW;
           this.fiberType = fiberType;
           this.flatKnitSubtype = flatKnitSubtype;
           this.category = category;
           this.codeSap = codeSap;
           this.regInfo = regInfo;
    }

    

    /**
     * Gets the transactionId value for this PLMMaterialRow.
     * 
     * @return transactionId
     */
    public java.lang.String getTransactionId() {
        return transactionId;
    }


    /**
     * Sets the transactionId value for this PLMMaterialRow.
     * 
     * @param transactionId
     */
    public void setTransactionId(java.lang.String transactionId) {
        this.transactionId = transactionId;
    }


    /**
     * Gets the materialType value for this PLMMaterialRow.
     * 
     * @return materialType
     */
    public java.lang.String getMaterialType() {
        return materialType;
    }


    /**
     * Sets the materialType value for this PLMMaterialRow.
     * 
     * @param materialType
     */
    public void setMaterialType(java.lang.String materialType) {
        this.materialType = materialType;
    }


    /**
     * Gets the eventType value for this PLMMaterialRow.
     * 
     * @return eventType
     */
    public java.lang.String getEventType() {
        return eventType;
    }


    /**
     * Sets the eventType value for this PLMMaterialRow.
     * 
     * @param eventType
     */
    public void setEventType(java.lang.String eventType) {
        this.eventType = eventType;
    }


    /**
     * Gets the materialID value for this PLMMaterialRow.
     * 
     * @return materialID
     */
    public java.math.BigInteger getMaterialID() {
        return materialID;
    }


    /**
     * Sets the materialID value for this PLMMaterialRow.
     * 
     * @param materialID
     */
    public void setMaterialID(java.math.BigInteger materialID) {
        this.materialID = materialID;
    }


    /**
     * Gets the name value for this PLMMaterialRow.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this PLMMaterialRow.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the status value for this PLMMaterialRow.
     * 
     * @return status
     */
    public java.lang.String getStatus() {
        return status;
    }


    /**
     * Sets the status value for this PLMMaterialRow.
     * 
     * @param status
     */
    public void setStatus(java.lang.String status) {
        this.status = status;
    }
	
	/**
     * Gets the outSourced value for this PLMMaterialRow.
     * 
     * @return outSourced
     */
    public java.lang.String getOutSourced(){
    	return outSourced;
    }


    /**
     * Sets the outSourced value for this PLMMaterialRow.
     * 
     * @param outSourced
     */
    public void setOutSourced(java.lang.String outSourced) {
        this.outSourced = outSourced;
    }


    /**
     * Gets the brand value for this PLMMaterialRow.
     * 
     * @return brand
     */
    public java.lang.String getBrand() {
        return brand;
    }


    /**
     * Sets the brand value for this PLMMaterialRow.
     * 
     * @param brand
     */
    public void setBrand(java.lang.String brand) {
        this.brand = brand;
    }


    /**
     * Gets the sourcing value for this PLMMaterialRow.
     * 
     * @return sourcing
     */
    public java.lang.String getSourcing() {
        return sourcing;
    }


    /**
     * Sets the sourcing value for this PLMMaterialRow.
     * 
     * @param sourcing
     */
    public void setSourcing(java.lang.String sourcing) {
        this.sourcing = sourcing;
    }


    /**
     * Gets the materialUOM value for this PLMMaterialRow.
     * 
     * @return materialUOM
     */
    public java.lang.String getMaterialUOM() {
        return materialUOM;
    }


    /**
     * Sets the materialUOM value for this PLMMaterialRow.
     * 
     * @param materialUOM
     */
    public void setMaterialUOM(java.lang.String materialUOM) {
        this.materialUOM = materialUOM;
    }


    /**
     * Gets the productEndUse value for this PLMMaterialRow.
     * 
     * @return productEndUse
     */
    public java.lang.String getProductEndUse() {
        return productEndUse;
    }


    /**
     * Sets the productEndUse value for this PLMMaterialRow.
     * 
     * @param productEndUse
     */
    public void setProductEndUse(java.lang.String productEndUse) {
        this.productEndUse = productEndUse;
    }


    /**
     * Gets the procurementUOM value for this PLMMaterialRow.
     * 
     * @return procurementUOM
     */
    public java.lang.String getProcurementUOM() {
        return procurementUOM;
    }


    /**
     * Sets the procurementUOM value for this PLMMaterialRow.
     * 
     * @param procurementUOM
     */
    public void setProcurementUOM(java.lang.String procurementUOM) {
        this.procurementUOM = procurementUOM;
    }


    /**
     * Gets the referencNo value for this PLMMaterialRow.
     * 
     * @return referencNo
     */
    public java.lang.String getReferencNo() {
        return referencNo;
    }


    /**
     * Sets the referencNo value for this PLMMaterialRow.
     * 
     * @param referencNo
     */
    public void setReferencNo(java.lang.String referencNo) {
        this.referencNo = referencNo;
    }


    /**
     * Gets the description value for this PLMMaterialRow.
     * 
     * @return description
     */
    public java.lang.String getDescription() {
        return description;
    }


    /**
     * Sets the description value for this PLMMaterialRow.
     * 
     * @param description
     */
    public void setDescription(java.lang.String description) {
        this.description = description;
    }


    /**
     * Gets the materialSupplierRef value for this PLMMaterialRow.
     * 
     * @return materialSupplierRef
     */
    public java.lang.String getMaterialSupplierRef() {
        return materialSupplierRef;
    }


    /**
     * Sets the materialSupplierRef value for this PLMMaterialRow.
     * 
     * @param materialSupplierRef
     */
    public void setMaterialSupplierRef(java.lang.String materialSupplierRef) {
        this.materialSupplierRef = materialSupplierRef;
    }


    /**
     * Gets the price value for this PLMMaterialRow.
     * 
     * @return price
     */
    public java.lang.Float getPrice() {
        return price;
    }


    /**
     * Sets the price value for this PLMMaterialRow.
     * 
     * @param price
     */
    public void setPrice(java.lang.Float price) {
        this.price = price;
    }


    /**
     * Gets the type value for this PLMMaterialRow.
     * 
     * @return type
     */
    public java.lang.String getType() {
        return type;
    }


    /**
     * Sets the type value for this PLMMaterialRow.
     * 
     * @param type
     */
    public void setType(java.lang.String type) {
        this.type = type;
    }


    /**
     * Gets the finish value for this PLMMaterialRow.
     * 
     * @return finish
     */
    public java.lang.String getFinish() {
        return finish;
    }


    /**
     * Sets the finish value for this PLMMaterialRow.
     * 
     * @param finish
     */
    public void setFinish(java.lang.String finish) {
        this.finish = finish;
    }


    /**
     * Gets the fiberContent value for this PLMMaterialRow.
     * 
     * @return fiberContent
     */
    public java.lang.String getFiberContent() {
        return fiberContent;
    }


    /**
     * Sets the fiberContent value for this PLMMaterialRow.
     * 
     * @param fiberContent
     */
    public void setFiberContent(java.lang.String fiberContent) {
        this.fiberContent = fiberContent;
    }


    /**
     * Gets the structure value for this PLMMaterialRow.
     * 
     * @return structure
     */
    public java.lang.String getStructure() {
        return structure;
    }


    /**
     * Sets the structure value for this PLMMaterialRow.
     * 
     * @param structure
     */
    public void setStructure(java.lang.String structure) {
        this.structure = structure;
    }


    /**
     * Gets the yarn_Count_Size value for this PLMMaterialRow.
     * 
     * @return yarn_Count_Size
     */
    public java.lang.String getYarn_Count_Size() {
        return yarn_Count_Size;
    }


    /**
     * Sets the yarn_Count_Size value for this PLMMaterialRow.
     * 
     * @param yarn_Count_Size
     */
    public void setYarn_Count_Size(java.lang.String yarn_Count_Size) {
        this.yarn_Count_Size = yarn_Count_Size;
    }


    /**
     * Gets the weight value for this PLMMaterialRow.
     * 
     * @return weight
     */
    public java.lang.String getWeight() {
        return weight;
    }


    /**
     * Sets the weight value for this PLMMaterialRow.
     * 
     * @param weight
     */
    public void setWeight(java.lang.String weight) {
        this.weight = weight;
    }


    /**
     * Gets the widthUOM value for this PLMMaterialRow.
     * 
     * @return widthUOM
     */
    public java.lang.String getWidthUOM() {
        return widthUOM;
    }


    /**
     * Sets the widthUOM value for this PLMMaterialRow.
     * 
     * @param widthUOM
     */
    public void setWidthUOM(java.lang.String widthUOM) {
        this.widthUOM = widthUOM;
    }


    /**
     * Gets the weightUOM value for this PLMMaterialRow.
     * 
     * @return weightUOM
     */
    public java.lang.String getWeightUOM() {
        return weightUOM;
    }


    /**
     * Sets the weightUOM value for this PLMMaterialRow.
     * 
     * @param weightUOM
     */
    public void setWeightUOM(java.lang.String weightUOM) {
        this.weightUOM = weightUOM;
    }


    /**
     * Gets the width value for this PLMMaterialRow.
     * 
     * @return width
     */
    public java.lang.String getWidth() {
        return width;
    }


    /**
     * Sets the width value for this PLMMaterialRow.
     * 
     * @param width
     */
    public void setWidth(java.lang.String width) {
        this.width = width;
    }


    /**
     * Gets the knitCharacteristic value for this PLMMaterialRow.
     * 
     * @return knitCharacteristic
     */
    public java.lang.String getKnitCharacteristic() {
        return knitCharacteristic;
    }


    /**
     * Sets the knitCharacteristic value for this PLMMaterialRow.
     * 
     * @param knitCharacteristic
     */
    public void setKnitCharacteristic(java.lang.String knitCharacteristic) {
        this.knitCharacteristic = knitCharacteristic;
    }


    /**
     * Gets the knitSubtype value for this PLMMaterialRow.
     * 
     * @return knitSubtype
     */
    public java.lang.String getKnitSubtype() {
        return knitSubtype;
    }


    /**
     * Sets the knitSubtype value for this PLMMaterialRow.
     * 
     * @param knitSubtype
     */
    public void setKnitSubtype(java.lang.String knitSubtype) {
        this.knitSubtype = knitSubtype;
    }


    /**
     * Gets the walesxCoarseperinch value for this PLMMaterialRow.
     * 
     * @return walesxCoarseperinch
     */
    public java.lang.String getWalesxCoarseperinch() {
        return walesxCoarseperinch;
    }


    /**
     * Sets the walesxCoarseperinch value for this PLMMaterialRow.
     * 
     * @param walesxCoarseperinch
     */
    public void setWalesxCoarseperinch(java.lang.String walesxCoarseperinch) {
        this.walesxCoarseperinch = walesxCoarseperinch;
    }


    /**
     * Gets the shrinkage value for this PLMMaterialRow.
     * 
     * @return shrinkage
     */
    public java.lang.String getShrinkage() {
        return shrinkage;
    }


    /**
     * Sets the shrinkage value for this PLMMaterialRow.
     * 
     * @param shrinkage
     */
    public void setShrinkage(java.lang.String shrinkage) {
        this.shrinkage = shrinkage;
    }


    /**
     * Gets the elongation value for this PLMMaterialRow.
     * 
     * @return elongation
     */
    public java.lang.String getElongation() {
        return elongation;
    }


    /**
     * Sets the elongation value for this PLMMaterialRow.
     * 
     * @param elongation
     */
    public void setElongation(java.lang.String elongation) {
        this.elongation = elongation;
    }


    /**
     * Gets the diameter value for this PLMMaterialRow.
     * 
     * @return diameter
     */
    public java.lang.String getDiameter() {
        return diameter;
    }


    /**
     * Sets the diameter value for this PLMMaterialRow.
     * 
     * @param diameter
     */
    public void setDiameter(java.lang.String diameter) {
        this.diameter = diameter;
    }

    /**
     * Gets the utilLote value for this PLMMaterialRow.
     * 
     * @return utilLote
     */
    public java.lang.String getUtilLote() {
        return utilLote;
    }


    /**
     * Sets the utilLote value for this PLMMaterialRow.
     * 
     * @param utilLote
     */
    public void setUtilLote(java.lang.String utilLote) {
        this.utilLote = utilLote;
    }
    
    /**
     * Gets the client value for this PLMMaterialRow.
     * 
     * @return client
     */
    public java.lang.String getClient() {
        return client;
    }


    /**
     * Sets the client value for this PLMMaterialRow.
     * 
     * @param client
     */
    public void setClient(java.lang.String client) {
        this.client = client;
    }

    /**
     * Gets the warpxWeftCount value for this PLMMaterialRow.
     * 
     * @return warpxWeftCount
     */
    public java.lang.String getWarpxWeftCount() {
        return warpxWeftCount;
    }


    /**
     * Sets the warpxWeftCount value for this PLMMaterialRow.
     * 
     * @param warpxWeftCount
     */
    public void setWarpxWeftCount(java.lang.String warpxWeftCount) {
        this.warpxWeftCount = warpxWeftCount;
    }


    /**
     * Gets the picksCount value for this PLMMaterialRow.
     * 
     * @return picksCount
     */
    public java.lang.String getPicksCount() {
        return picksCount;
    }


    /**
     * Sets the picksCount value for this PLMMaterialRow.
     * 
     * @param picksCount
     */
    public void setPicksCount(java.lang.String picksCount) {
        this.picksCount = picksCount;
    }


    /**
     * Gets the thickness value for this PLMMaterialRow.
     * 
     * @return thickness
     */
    public java.lang.String getThickness() {
        return thickness;
    }


    /**
     * Sets the thickness value for this PLMMaterialRow.
     * 
     * @param thickness
     */
    public void setThickness(java.lang.String thickness) {
        this.thickness = thickness;
    }


    /**
     * Gets the embossing value for this PLMMaterialRow.
     * 
     * @return embossing
     */
    public java.lang.String getEmbossing() {
        return embossing;
    }


    /**
     * Sets the embossing value for this PLMMaterialRow.
     * 
     * @param embossing
     */
    public void setEmbossing(java.lang.String embossing) {
        this.embossing = embossing;
    }


    /**
     * Gets the origin value for this PLMMaterialRow.
     * 
     * @return origin
     */
    public java.lang.String getOrigin() {
        return origin;
    }


    /**
     * Sets the origin value for this PLMMaterialRow.
     * 
     * @param origin
     */
    public void setOrigin(java.lang.String origin) {
        this.origin = origin;
    }


    /**
     * Gets the content value for this PLMMaterialRow.
     * 
     * @return content
     */
    public java.lang.String getContent() {
        return content;
    }


    /**
     * Sets the content value for this PLMMaterialRow.
     * 
     * @param content
     */
    public void setContent(java.lang.String content) {
        this.content = content;
    }


    /**
     * Gets the size value for this PLMMaterialRow.
     * 
     * @return size
     */
    public java.lang.String getSize() {
        return size;
    }


    /**
     * Sets the size value for this PLMMaterialRow.
     * 
     * @param size
     */
    public void setSize(java.lang.String size) {
        this.size = size;
    }


    /**
     * Gets the subtype value for this PLMMaterialRow.
     * 
     * @return subtype
     */
    public java.lang.String getSubtype() {
        return subtype;
    }


    /**
     * Sets the subtype value for this PLMMaterialRow.
     * 
     * @param subtype
     */
    public void setSubtype(java.lang.String subtype) {
        this.subtype = subtype;
    }


    /**
     * Gets the noofholes value for this PLMMaterialRow.
     * 
     * @return noofholes
     */
    public java.lang.String getNoofholes() {
        return noofholes;
    }


    /**
     * Sets the noofholes value for this PLMMaterialRow.
     * 
     * @param noofholes
     */
    public void setNoofholes(java.lang.String noofholes) {
        this.noofholes = noofholes;
    }


    /**
     * Gets the dimension value for this PLMMaterialRow.
     * 
     * @return dimension
     */
    public java.lang.String getDimension() {
        return dimension;
    }


    /**
     * Sets the dimension value for this PLMMaterialRow.
     * 
     * @param dimension
     */
    public void setDimension(java.lang.String dimension) {
        this.dimension = dimension;
    }


    /**
     * Gets the threadType value for this PLMMaterialRow.
     * 
     * @return threadType
     */
    public java.lang.String getThreadType() {
        return threadType;
    }


    /**
     * Sets the threadType value for this PLMMaterialRow.
     * 
     * @param threadType
     */
    public void setThreadType(java.lang.String threadType) {
        this.threadType = threadType;
    }


    /**
     * Gets the noofstitches value for this PLMMaterialRow.
     * 
     * @return noofstitches
     */
    public java.lang.String getNoofstitches() {
        return noofstitches;
    }


    /**
     * Sets the noofstitches value for this PLMMaterialRow.
     * 
     * @param noofstitches
     */
    public void setNoofstitches(java.lang.String noofstitches) {
        this.noofstitches = noofstitches;
    }


    /**
     * Gets the threadContent value for this PLMMaterialRow.
     * 
     * @return threadContent
     */
    public java.lang.String getThreadContent() {
        return threadContent;
    }


    /**
     * Sets the threadContent value for this PLMMaterialRow.
     * 
     * @param threadContent
     */
    public void setThreadContent(java.lang.String threadContent) {
        this.threadContent = threadContent;
    }


    /**
     * Gets the comment value for this PLMMaterialRow.
     * 
     * @return comment
     */
    public java.lang.String getComment() {
        return comment;
    }


    /**
     * Sets the comment value for this PLMMaterialRow.
     * 
     * @param comment
     */
    public void setComment(java.lang.String comment) {
        this.comment = comment;
    }


    /**
     * Gets the warningInstructions value for this PLMMaterialRow.
     * 
     * @return warningInstructions
     */
    public java.lang.String getWarningInstructions() {
        return warningInstructions;
    }


    /**
     * Sets the warningInstructions value for this PLMMaterialRow.
     * 
     * @param warningInstructions
     */
    public void setWarningInstructions(java.lang.String warningInstructions) {
        this.warningInstructions = warningInstructions;
    }


    /**
     * Gets the referencenumber value for this PLMMaterialRow.
     * 
     * @return referencenumber
     */
    public java.lang.String getReferencenumber() {
        return referencenumber;
    }


    /**
     * Sets the referencenumber value for this PLMMaterialRow.
     * 
     * @param referencenumber
     */
    public void setReferencenumber(java.lang.String referencenumber) {
        this.referencenumber = referencenumber;
    }


    /**
     * Gets the construction value for this PLMMaterialRow.
     * 
     * @return construction
     */
    public java.lang.String getConstruction() {
        return construction;
    }


    /**
     * Sets the construction value for this PLMMaterialRow.
     * 
     * @param construction
     */
    public void setConstruction(java.lang.String construction) {
        this.construction = construction;
    }


    /**
     * Gets the GSM value for this PLMMaterialRow.
     * 
     * @return GSM
     */
    public java.lang.String getGSM() {
        return GSM;
    }


    /**
     * Sets the GSM value for this PLMMaterialRow.
     * 
     * @param GSM
     */
    public void setGSM(java.lang.String GSM) {
        this.GSM = GSM;
    }


    /**
     * Gets the yarnQuality value for this PLMMaterialRow.
     * 
     * @return yarnQuality
     */
    public java.lang.String getYarnQuality() {
        return yarnQuality;
    }


    /**
     * Sets the yarnQuality value for this PLMMaterialRow.
     * 
     * @param yarnQuality
     */
    public void setYarnQuality(java.lang.String yarnQuality) {
        this.yarnQuality = yarnQuality;
    }


    /**
     * Gets the yarnCount value for this PLMMaterialRow.
     * 
     * @return yarnCount
     */
    public java.lang.String getYarnCount() {
        return yarnCount;
    }


    /**
     * Sets the yarnCount value for this PLMMaterialRow.
     * 
     * @param yarnCount
     */
    public void setYarnCount(java.lang.String yarnCount) {
        this.yarnCount = yarnCount;
    }


    /**
     * Gets the yarnType value for this PLMMaterialRow.
     * 
     * @return yarnType
     */
    public java.lang.String getYarnType() {
        return yarnType;
    }


    /**
     * Sets the yarnType value for this PLMMaterialRow.
     * 
     * @param yarnType
     */
    public void setYarnType(java.lang.String yarnType) {
        this.yarnType = yarnType;
    }


    /**
     * Gets the unitCount value for this PLMMaterialRow.
     * 
     * @return unitCount
     */
    public java.lang.String getUnitCount() {
        return unitCount;
    }


    /**
     * Sets the unitCount value for this PLMMaterialRow.
     * 
     * @param unitCount
     */
    public void setUnitCount(java.lang.String unitCount) {
        this.unitCount = unitCount;
    }


    /**
     * Gets the TPI value for this PLMMaterialRow.
     * 
     * @return TPI
     */
    public java.math.BigInteger getTPI() {
        return TPI;
    }


    /**
     * Sets the TPI value for this PLMMaterialRow.
     * 
     * @param TPI
     */
    public void setTPI(java.math.BigInteger TPI) {
        this.TPI = TPI;
    }


    /**
     * Gets the twist value for this PLMMaterialRow.
     * 
     * @return twist
     */
    public java.lang.String getTwist() {
        return twist;
    }


    /**
     * Sets the twist value for this PLMMaterialRow.
     * 
     * @param twist
     */
    public void setTwist(java.lang.String twist) {
        this.twist = twist;
    }


    /**
     * Gets the noofFilaments value for this PLMMaterialRow.
     * 
     * @return noofFilaments
     */
    public java.lang.String getNoofFilaments() {
        return noofFilaments;
    }


    /**
     * Sets the noofFilaments value for this PLMMaterialRow.
     * 
     * @param noofFilaments
     */
    public void setNoofFilaments(java.lang.String noofFilaments) {
        this.noofFilaments = noofFilaments;
    }


    /**
     * Gets the noofEnds value for this PLMMaterialRow.
     * 
     * @return noofEnds
     */
    public java.lang.String getNoofEnds() {
        return noofEnds;
    }


    /**
     * Sets the noofEnds value for this PLMMaterialRow.
     * 
     * @param noofEnds
     */
    public void setNoofEnds(java.lang.String noofEnds) {
        this.noofEnds = noofEnds;
    }


    /**
     * Gets the vendorId value for this PLMMaterialRow.
     * 
     * @return vendorId
     */
    public java.lang.String getVendorId() {
        return vendorId;
    }


    /**
     * Sets the vendorId value for this PLMMaterialRow.
     * 
     * @param vendorId
     */
    public void setVendorId(java.lang.String vendorId) {
        this.vendorId = vendorId;
    }


    /**
     * Gets the yarnSubtype value for this PLMMaterialRow.
     * 
     * @return yarnSubtype
     */
    public java.lang.String getYarnSubtype() {
        return yarnSubtype;
    }


    /**
     * Sets the yarnSubtype value for this PLMMaterialRow.
     * 
     * @param yarnSubtype
     */
    public void setYarnSubtype(java.lang.String yarnSubtype) {
        this.yarnSubtype = yarnSubtype;
    }


    /**
     * Gets the gauge value for this PLMMaterialRow.
     * 
     * @return gauge
     */
    public java.lang.String getGauge() {
        return gauge;
    }


    /**
     * Sets the gauge value for this PLMMaterialRow.
     * 
     * @param gauge
     */
    public void setGauge(java.lang.String gauge) {
        this.gauge = gauge;
    }


    /**
     * Gets the centro value for this PLMMaterialRow.
     * 
     * @return centro
     */
    public java.lang.String getCentro() {
        return centro;
    }


    /**
     * Sets the centro value for this PLMMaterialRow.
     * 
     * @param centro
     */
    public void setCentro(java.lang.String centro) {
        this.centro = centro;
    }


    /**
     * Gets the productType value for this PLMMaterialRow.
     * 
     * @return productType
     */
    public java.lang.String getProductType() {
        return productType;
    }


    /**
     * Sets the productType value for this PLMMaterialRow.
     * 
     * @param productType
     */
    public void setProductType(java.lang.String productType) {
        this.productType = productType;
    }


    /**
     * Gets the productSubGroup value for this PLMMaterialRow.
     * 
     * @return productSubGroup
     */
    public java.lang.String getProductSubGroup() {
        return productSubGroup;
    }


    /**
     * Sets the productSubGroup value for this PLMMaterialRow.
     * 
     * @param productSubGroup
     */
    public void setProductSubGroup(java.lang.String productSubGroup) {
        this.productSubGroup = productSubGroup;
    }


    /**
     * Gets the articleGroup value for this PLMMaterialRow.
     * 
     * @return articleGroup
     */
    public java.lang.String getArticleGroup() {
        return articleGroup;
    }


    /**
     * Sets the articleGroup value for this PLMMaterialRow.
     * 
     * @param articleGroup
     */
    public void setArticleGroup(java.lang.String articleGroup) {
        this.articleGroup = articleGroup;
    }


    /**
     * Gets the grupoMateriales3 value for this PLMMaterialRow.
     * 
     * @return grupoMateriales3
     */
    public java.lang.String getGrupoMateriales3() {
        return grupoMateriales3;
    }


    /**
     * Sets the grupoMateriales3 value for this PLMMaterialRow.
     * 
     * @param grupoMateriales3
     */
    public void setGrupoMateriales3(java.lang.String grupoMateriales3) {
        this.grupoMateriales3 = grupoMateriales3;
    }


    /**
     * Gets the categoriaValoracion value for this PLMMaterialRow.
     * 
     * @return categoriaValoracion
     */
    public java.lang.String getCategoriaValoracion() {
        return categoriaValoracion;
    }


    /**
     * Sets the categoriaValoracion value for this PLMMaterialRow.
     * 
     * @param categoriaValoracion
     */
    public void setCategoriaValoracion(java.lang.String categoriaValoracion) {
        this.categoriaValoracion = categoriaValoracion;
    }


    /**
     * Gets the unidadAlternativa value for this PLMMaterialRow.
     * 
     * @return unidadAlternativa
     */
    public java.lang.String getUnidadAlternativa() {
        return procurementUOM;
    }


    /**
     * Sets the unidadAlternativa value for this PLMMaterialRow.
     * 
     * @param unidadAlternativa
     */
    public void setUnidadAlternativa(java.lang.String procurementUOM) {
        this.unidadAlternativa = procurementUOM;
    }


    /**
     * Gets the conversion value for this PLMMaterialRow.
     * 
     * @return conversion
     */
    public java.lang.String getConversion() {
        return conversion;
    }


    /**
     * Sets the conversion value for this PLMMaterialRow.
     * 
     * @param conversion
     */
    public void setConversion(java.lang.String conversion) {
        this.conversion = conversion;
    }


    /**
     * Gets the textoPedido value for this PLMMaterialRow.
     * 
     * @return textoPedido
     */
    public java.lang.String getTextoPedido() {
        return textoPedido;
    }


    /**
     * Sets the textoPedido value for this PLMMaterialRow.
     * 
     * @param textoPedido
     */
    public void setTextoPedido(java.lang.String textoPedido) {
        this.textoPedido = textoPedido;
    }


    /**
     * Gets the sistema_origen value for this PLMMaterialRow.
     * 
     * @return sistema_origen
     */
    public java.lang.String getSistema_origen() {
        return sistema_origen;
    }


    /**
     * Sets the sistema_origen value for this PLMMaterialRow.
     * 
     * @param sistema_origen
     */
    public void setSistema_origen(java.lang.String sistema_origen) {
        this.sistema_origen = sistema_origen;
    }


    /**
     * Gets the identificador_sp value for this PLMMaterialRow.
     * 
     * @return identificador_sp
     */
    public java.lang.String getIdentificador_sp() {
        return identificador_sp;
    }


    /**
     * Sets the identificador_sp value for this PLMMaterialRow.
     * 
     * @param identificador_sp
     */
    public void setIdentificador_sp(java.lang.String identificador_sp) {
        this.identificador_sp = identificador_sp;
    }


    /**
     * Gets the base value for this PLMMaterialRow.
     * 
     * @return base
     */
    public java.lang.String getBase() {
        return base;
    }


    /**
     * Sets the base value for this PLMMaterialRow.
     * 
     * @param base
     */
    public void setBase(java.lang.String base) {
        this.base = base;
    }

    /**
     * Gets the convFactor value for this PLMMaterialRow.
     * 
     * @return convFactor
     */
    public java.lang.String getConvFactor() {
        return convFactor;
    }


    /**
     * Sets the convFactor value for this PLMMaterialRow.
     * 
     * @param convFactor
     */
    public void setConvFactor(java.lang.String convFactor) {
        this.convFactor = convFactor;
    }

    /**
     * Gets the unidadAlternativa2 value for this PLMMaterialRow.
     * 
     * @return unidadAlternativa2
     */
    public java.lang.String getUnidadAlternativa2() {
        return unidadAlternativa2;
    }


    /**
     * Sets the unidadAlternativa2 value for this PLMMaterialRow.
     * 
     * @param unidadAlternativa2
     */
    public void setUnidadAlternativa2(java.lang.String unidadAlternativa2) {
        this.unidadAlternativa2 = unidadAlternativa2;
    }
    
    
    /**
     * Gets the lines value for this PLMMaterialRow.
     * 
     * @return lines
     */
    public java.lang.String getLines() {
        return lines;
    }


    /**
     * Sets the lines value for this PLMMaterialRow.
     * 
     * @param lines
     */
    public void setLines(java.lang.String lines) {
        this.lines = lines;
    }


    /**
     * Gets the positions value for this PLMMaterialRow.
     * 
     * @return positions
     */
    public java.lang.String getPositions() {
        return positions;
    }


    /**
     * Sets the positions value for this PLMMaterialRow.
     * 
     * @param positions
     */
    public void setPositions(java.lang.String positions) {
        this.positions = positions;
    }


    /**
     * Gets the characteristic value for this PLMMaterialRow.
     * 
     * @return characteristic
     */
    public java.lang.String getCharacteristic() {
        return characteristic;
    }


    /**
     * Sets the characteristic value for this PLMMaterialRow.
     * 
     * @param characteristic
     */
    public void setCharacteristic(java.lang.String characteristic) {
        this.characteristic = characteristic;
    }


    /**
     * Gets the consumption value for this PLMMaterialRow.
     * 
     * @return consumption
     */
    public java.lang.String getConsumption() {
        return consumption;
    }


    /**
     * Sets the consumption value for this PLMMaterialRow.
     * 
     * @param consumption
     */
    public void setConsumption(java.lang.String consumption) {
        this.consumption = consumption;
    }


    /**
     * Gets the length value for this PLMMaterialRow.
     * 
     * @return length
     */
    public java.lang.String getLength() {
        return length;
    }


    /**
     * Sets the length value for this PLMMaterialRow.
     * 
     * @param length
     */
    public void setLength(java.lang.String length) {
        this.length = length;
    }


    /**
     * Gets the leadTime value for this PLMMaterialRow.
     * 
     * @return leadTime
     */
    public java.lang.String getLeadTime() {
        return leadTime;
    }


    /**
     * Sets the leadTime value for this PLMMaterialRow.
     * 
     * @param leadTime
     */
    public void setLeadTime(java.lang.String leadTime) {
        this.leadTime = leadTime;
    }


    /**
     * Gets the presentation value for this PLMMaterialRow.
     * 
     * @return presentation   * Presentation
     */
    public java.lang.String getPresentation() {
        return presentation;
    }


    /**
     * Sets the presentation value for this PLMMaterialRow.
     * 
     * @param presentation   * Presentation
     */
    public void setPresentation(java.lang.String presentation) {
        this.presentation = presentation;
    }


    /**
     * Gets the certification value for this PLMMaterialRow.
     * 
     * @return certification   * Certification
     */
    public java.lang.String getCertification() {
        return certification;
    }


    /**
     * Sets the certification value for this PLMMaterialRow.
     * 
     * @param certification   * Certification
     */
    public void setCertification(java.lang.String certification) {
        this.certification = certification;
    }
	
	
	/**
     * Gets the plantprocess value for this PLMMaterialRow.
     * 
     * @return plantprocess   * plantProcess
     */
    public java.lang.String getProPlanta() {
        return plantProcess;
    }


    /**
     * Sets the plantProcess value for this PLMMaterialRow.
     * 
     * @param plantProcess   * plantProcess
     */
    public void setProPlanta(java.lang.String plantProcess) {
        this.plantProcess = plantProcess;
    }


    /**
     * Gets the elongationL value for this PLMMaterialRow.
     * 
     * @return elongationL   * Elongation - L
     */
    public java.lang.String getElongationL() {
        return elongationL;
    }


    /**
     * Sets the elongationL value for this PLMMaterialRow.
     * 
     * @param elongationL   * Elongation - L
     */
    public void setElongationL(java.lang.String elongationL) {
        this.elongationL = elongationL;
    }


    /**
     * Gets the elongationW value for this PLMMaterialRow.
     * 
     * @return elongationW   * Elongation - W
     */
    public java.lang.String getElongationW() {
        return elongationW;
    }


    /**
     * Sets the elongationW value for this PLMMaterialRow.
     * 
     * @param elongationW   * Elongation - W
     */
    public void setElongationW(java.lang.String elongationW) {
        this.elongationW = elongationW;
    }


    /**
     * Gets the shrinkageL value for this PLMMaterialRow.
     * 
     * @return shrinkageL   * Shrinkage - L
     */
    public java.lang.String getShrinkageL() {
        return shrinkageL;
    }


    /**
     * Sets the shrinkageL value for this PLMMaterialRow.
     * 
     * @param shrinkageL   * Shrinkage - L
     */
    public void setShrinkageL(java.lang.String shrinkageL) {
        this.shrinkageL = shrinkageL;
    }


    /**
     * Gets the shrinkageW value for this PLMMaterialRow.
     * 
     * @return shrinkageW   * Shrinkage - W
     */
    public java.lang.String getShrinkageW() {
        return shrinkageW;
    }


    /**
     * Sets the shrinkageW value for this PLMMaterialRow.
     * 
     * @param shrinkageW   * Shrinkage - W
     */
    public void setShrinkageW(java.lang.String shrinkageW) {
        this.shrinkageW = shrinkageW;
    }


    /**
     * Gets the fiberType value for this PLMMaterialRow.
     * 
     * @return fiberType   * Fiber Type
     */
    public java.lang.String getFiberType() {
        return fiberType;
    }


    /**1
     * Sets the fiberType value for this PLMMaterialRow.
     * 
     * @param fiberType   * Fiber Type
     */
    public void setFiberType(java.lang.String fiberType) {
        this.fiberType = fiberType;
    }


    /**
     * Gets the flatKnitSubtype value for this PLMMaterialRow.
     * 
     * @return flatKnitSubtype   * Flat Knit Subtype
     */
    public java.lang.String getFlatKnitSubtype() {
        return flatKnitSubtype;
    }


    /**
     * Sets the flatKnitSubtype value for this PLMMaterialRow.
     * 
     * @param flatKnitSubtype   * Flat Knit Subtype
     */
    public void setFlatKnitSubtype(java.lang.String flatKnitSubtype) {
        this.flatKnitSubtype = flatKnitSubtype;
    }


    /**
     * Gets the category value for this PLMMaterialRow.
     * 
     * @return category   * Category
     */
    public java.lang.String getCategory() {
        return category;
    }


    /**
     * Sets the category value for this PLMMaterialRow.
     * 
     * @param category   * Category
     */
    public void setCategory(java.lang.String category) {
        this.category = category;
    }


    /**
     * Gets the codeSap value for this PLMMaterialRow.
     * 
     * @return codeSap   * Codigo Material SAP
     */
    public java.math.BigInteger getCodeSap() {
        return codeSap;
    }


    /**
     * Sets the codeSap value for this PLMMaterialRow.
     * 
     * @param codeSap   * Codigo Material SAP
     */
    public void setCodeSap(java.math.BigInteger codeSap) {
        this.codeSap = codeSap;
    }


    /**
     * Gets the regInfo value for this PLMMaterialRow.
     * 
     * @return regInfo
     */
    public com.crystal.wc.interfaces.outbound.webservices.PLMmaterialS4.PLMMaterialRowRegInfo[] getRegInfo() {
        return regInfo;
    }


    /**
     * Sets the regInfo value for this PLMMaterialRow.
     * 
     * @param regInfo
     */
    public void setRegInfo(com.crystal.wc.interfaces.outbound.webservices.PLMmaterialS4.PLMMaterialRowRegInfo[] regInfo) {
        this.regInfo = regInfo;
    }

    public com.crystal.wc.interfaces.outbound.webservices.PLMmaterialS4.PLMMaterialRowRegInfo getRegInfo(int i) {
        return this.regInfo[i];
    }

    public void setRegInfo(int i, com.crystal.wc.interfaces.outbound.webservices.PLMmaterialS4.PLMMaterialRowRegInfo _value) {
        this.regInfo[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof PLMMaterialRow)) return false;
        PLMMaterialRow other = (PLMMaterialRow) obj;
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
            ((this.materialType==null && other.getMaterialType()==null) || 
             (this.materialType!=null &&
              this.materialType.equals(other.getMaterialType()))) &&
            ((this.eventType==null && other.getEventType()==null) || 
             (this.eventType!=null &&
              this.eventType.equals(other.getEventType()))) &&
            ((this.materialID==null && other.getMaterialID()==null) || 
             (this.materialID!=null &&
              this.materialID.equals(other.getMaterialID()))) &&
            ((this.name==null && other.getName()==null) || 
             (this.name!=null &&
              this.name.equals(other.getName()))) &&
            ((this.status==null && other.getStatus()==null) || 
             (this.status!=null &&
              this.status.equals(other.getStatus()))) &&
            ((this.outSourced==null && other.getOutSourced() ==null) || 
             (this.outSourced!=null &&
              this.outSourced.equals(other.getOutSourced()))) &&
            ((this.brand==null && other.getBrand()==null) || 
             (this.brand!=null &&
              this.brand.equals(other.getBrand()))) &&
            ((this.sourcing==null && other.getSourcing()==null) || 
             (this.sourcing!=null &&
              this.sourcing.equals(other.getSourcing()))) &&
            ((this.materialUOM==null && other.getMaterialUOM()==null) || 
             (this.materialUOM!=null &&
              this.materialUOM.equals(other.getMaterialUOM()))) &&
            ((this.productEndUse==null && other.getProductEndUse()==null) || 
             (this.productEndUse!=null &&
              this.productEndUse.equals(other.getProductEndUse()))) &&
            ((this.procurementUOM==null && other.getProcurementUOM()==null) || 
             (this.procurementUOM!=null &&
              this.procurementUOM.equals(other.getProcurementUOM()))) &&
            ((this.referencNo==null && other.getReferencNo()==null) || 
             (this.referencNo!=null &&
              this.referencNo.equals(other.getReferencNo()))) &&
            ((this.description==null && other.getDescription()==null) || 
             (this.description!=null &&
              this.description.equals(other.getDescription()))) &&
            ((this.materialSupplierRef==null && other.getMaterialSupplierRef()==null) || 
             (this.materialSupplierRef!=null &&
              this.materialSupplierRef.equals(other.getMaterialSupplierRef()))) &&
            ((this.price==null && other.getPrice()==null) || 
             (this.price!=null &&
              this.price.equals(other.getPrice()))) &&
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType()))) &&
            ((this.finish==null && other.getFinish()==null) || 
             (this.finish!=null &&
              this.finish.equals(other.getFinish()))) &&
            ((this.fiberContent==null && other.getFiberContent()==null) || 
             (this.fiberContent!=null &&
              this.fiberContent.equals(other.getFiberContent()))) &&
            ((this.structure==null && other.getStructure()==null) || 
             (this.structure!=null &&
              this.structure.equals(other.getStructure()))) &&
            ((this.yarn_Count_Size==null && other.getYarn_Count_Size()==null) || 
             (this.yarn_Count_Size!=null &&
              this.yarn_Count_Size.equals(other.getYarn_Count_Size()))) &&
            ((this.weight==null && other.getWeight()==null) || 
             (this.weight!=null &&
              this.weight.equals(other.getWeight()))) &&
            ((this.widthUOM==null && other.getWidthUOM()==null) || 
             (this.widthUOM!=null &&
              this.widthUOM.equals(other.getWidthUOM()))) &&
            ((this.weightUOM==null && other.getWeightUOM()==null) || 
             (this.weightUOM!=null &&
              this.weightUOM.equals(other.getWeightUOM()))) &&
            ((this.width==null && other.getWidth()==null) || 
             (this.width!=null &&
              this.width.equals(other.getWidth()))) &&
            ((this.knitCharacteristic==null && other.getKnitCharacteristic()==null) || 
             (this.knitCharacteristic!=null &&
              this.knitCharacteristic.equals(other.getKnitCharacteristic()))) &&
            ((this.knitSubtype==null && other.getKnitSubtype()==null) || 
             (this.knitSubtype!=null &&
              this.knitSubtype.equals(other.getKnitSubtype()))) &&
            ((this.walesxCoarseperinch==null && other.getWalesxCoarseperinch()==null) || 
             (this.walesxCoarseperinch!=null &&
              this.walesxCoarseperinch.equals(other.getWalesxCoarseperinch()))) &&
            ((this.shrinkage==null && other.getShrinkage()==null) || 
             (this.shrinkage!=null &&
              this.shrinkage.equals(other.getShrinkage()))) &&
            ((this.elongation==null && other.getElongation()==null) || 
             (this.elongation!=null &&
              this.elongation.equals(other.getElongation()))) &&
            ((this.diameter==null && other.getDiameter()==null) || 
             (this.diameter!=null &&
              this.diameter.equals(other.getDiameter()))) &&
            ((this.utilLote==null && other.getUtilLote()==null) || 
             (this.utilLote!=null &&
              this.utilLote.equals(other.getUtilLote()))) &&
            ((this.client==null && other.getClient()==null) || 
             (this.client!=null &&
              this.client.equals(other.getClient()))) &&            
            ((this.warpxWeftCount==null && other.getWarpxWeftCount()==null) || 
             (this.warpxWeftCount!=null &&
              this.warpxWeftCount.equals(other.getWarpxWeftCount()))) &&
            ((this.picksCount==null && other.getPicksCount()==null) || 
             (this.picksCount!=null &&
              this.picksCount.equals(other.getPicksCount()))) &&
            ((this.thickness==null && other.getThickness()==null) || 
             (this.thickness!=null &&
              this.thickness.equals(other.getThickness()))) &&
            ((this.embossing==null && other.getEmbossing()==null) || 
             (this.embossing!=null &&
              this.embossing.equals(other.getEmbossing()))) &&
            ((this.origin==null && other.getOrigin()==null) || 
             (this.origin!=null &&
              this.origin.equals(other.getOrigin()))) &&
            ((this.content==null && other.getContent()==null) || 
             (this.content!=null &&
              this.content.equals(other.getContent()))) &&
            ((this.size==null && other.getSize()==null) || 
             (this.size!=null &&
              this.size.equals(other.getSize()))) &&
            ((this.subtype==null && other.getSubtype()==null) || 
             (this.subtype!=null &&
              this.subtype.equals(other.getSubtype()))) &&
            ((this.noofholes==null && other.getNoofholes()==null) || 
             (this.noofholes!=null &&
              this.noofholes.equals(other.getNoofholes()))) &&
            ((this.dimension==null && other.getDimension()==null) || 
             (this.dimension!=null &&
              this.dimension.equals(other.getDimension()))) &&
            ((this.threadType==null && other.getThreadType()==null) || 
             (this.threadType!=null &&
              this.threadType.equals(other.getThreadType()))) &&
            ((this.noofstitches==null && other.getNoofstitches()==null) || 
             (this.noofstitches!=null &&
              this.noofstitches.equals(other.getNoofstitches()))) &&
            ((this.threadContent==null && other.getThreadContent()==null) || 
             (this.threadContent!=null &&
              this.threadContent.equals(other.getThreadContent()))) &&
            ((this.comment==null && other.getComment()==null) || 
             (this.comment!=null &&
              this.comment.equals(other.getComment()))) &&
            ((this.warningInstructions==null && other.getWarningInstructions()==null) || 
             (this.warningInstructions!=null &&
              this.warningInstructions.equals(other.getWarningInstructions()))) &&
            ((this.referencenumber==null && other.getReferencenumber()==null) || 
             (this.referencenumber!=null &&
              this.referencenumber.equals(other.getReferencenumber()))) &&
            ((this.construction==null && other.getConstruction()==null) || 
             (this.construction!=null &&
              this.construction.equals(other.getConstruction()))) &&
            ((this.GSM==null && other.getGSM()==null) || 
             (this.GSM!=null &&
              this.GSM.equals(other.getGSM()))) &&
            ((this.yarnQuality==null && other.getYarnQuality()==null) || 
             (this.yarnQuality!=null &&
              this.yarnQuality.equals(other.getYarnQuality()))) &&
            ((this.yarnCount==null && other.getYarnCount()==null) || 
             (this.yarnCount!=null &&
              this.yarnCount.equals(other.getYarnCount()))) &&
            ((this.yarnType==null && other.getYarnType()==null) || 
             (this.yarnType!=null &&
              this.yarnType.equals(other.getYarnType()))) &&
            ((this.unitCount==null && other.getUnitCount()==null) || 
             (this.unitCount!=null &&
              this.unitCount.equals(other.getUnitCount()))) &&
            ((this.TPI==null && other.getTPI()==null) || 
             (this.TPI!=null &&
              this.TPI.equals(other.getTPI()))) &&
            ((this.twist==null && other.getTwist()==null) || 
             (this.twist!=null &&
              this.twist.equals(other.getTwist()))) &&
            ((this.noofFilaments==null && other.getNoofFilaments()==null) || 
             (this.noofFilaments!=null &&
              this.noofFilaments.equals(other.getNoofFilaments()))) &&
            ((this.noofEnds==null && other.getNoofEnds()==null) || 
             (this.noofEnds!=null &&
              this.noofEnds.equals(other.getNoofEnds()))) &&
            ((this.vendorId==null && other.getVendorId()==null) || 
             (this.vendorId!=null &&
              this.vendorId.equals(other.getVendorId()))) &&
            ((this.yarnSubtype==null && other.getYarnSubtype()==null) || 
             (this.yarnSubtype!=null &&
              this.yarnSubtype.equals(other.getYarnSubtype()))) &&
            ((this.gauge==null && other.getGauge()==null) || 
             (this.gauge!=null &&
              this.gauge.equals(other.getGauge()))) &&
            ((this.centro==null && other.getCentro()==null) || 
             (this.centro!=null &&
              this.centro.equals(other.getCentro()))) &&
            ((this.productType==null && other.getProductType()==null) || 
             (this.productType!=null &&
              this.productType.equals(other.getProductType()))) &&
            ((this.productSubGroup==null && other.getProductSubGroup()==null) || 
             (this.productSubGroup!=null &&
              this.productSubGroup.equals(other.getProductSubGroup()))) &&
            ((this.articleGroup==null && other.getArticleGroup()==null) || 
             (this.articleGroup!=null &&
              this.articleGroup.equals(other.getArticleGroup()))) &&
            ((this.grupoMateriales3==null && other.getGrupoMateriales3()==null) || 
             (this.grupoMateriales3!=null &&
              this.grupoMateriales3.equals(other.getGrupoMateriales3()))) &&
            ((this.categoriaValoracion==null && other.getCategoriaValoracion()==null) || 
             (this.categoriaValoracion!=null &&
              this.categoriaValoracion.equals(other.getCategoriaValoracion()))) &&
            ((this.unidadAlternativa==null && other.getUnidadAlternativa()==null) || 
             (this.unidadAlternativa!=null &&
              this.unidadAlternativa.equals(other.getUnidadAlternativa()))) &&
            ((this.conversion==null && other.getConversion()==null) || 
             (this.conversion!=null &&
              this.conversion.equals(other.getConversion()))) &&
            ((this.textoPedido==null && other.getTextoPedido()==null) || 
             (this.textoPedido!=null &&
              this.textoPedido.equals(other.getTextoPedido()))) &&
            ((this.sistema_origen==null && other.getSistema_origen()==null) || 
             (this.sistema_origen!=null &&
              this.sistema_origen.equals(other.getSistema_origen()))) &&
            ((this.identificador_sp==null && other.getIdentificador_sp()==null) || 
             (this.identificador_sp!=null &&
              this.identificador_sp.equals(other.getIdentificador_sp()))) &&
            ((this.base==null && other.getBase()==null) || 
             (this.base!=null &&
              this.base.equals(other.getBase()))) &&
			((this.convFactor==null && other.getConvFactor()==null) || 
             (this.convFactor!=null &&
              this.convFactor.equals(other.getConvFactor()))) &&
			((this.unidadAlternativa2==null && other.getUnidadAlternativa2()==null) || 
		      (this.unidadAlternativa2!=null &&
		      this.unidadAlternativa2.equals(other.getUnidadAlternativa2()))) &&
            ((this.lines==null && other.getLines()==null) || 
             (this.lines!=null &&
              this.lines.equals(other.getLines()))) &&
            ((this.positions==null && other.getPositions()==null) || 
             (this.positions!=null &&
              this.positions.equals(other.getPositions()))) &&
            ((this.characteristic==null && other.getCharacteristic()==null) || 
             (this.characteristic!=null &&
              this.characteristic.equals(other.getCharacteristic()))) &&
            ((this.consumption==null && other.getConsumption()==null) || 
             (this.consumption!=null &&
              this.consumption.equals(other.getConsumption()))) &&
            ((this.length==null && other.getLength()==null) || 
             (this.length!=null &&
              this.length.equals(other.getLength()))) &&
            ((this.leadTime==null && other.getLeadTime()==null) || 
             (this.leadTime!=null &&
              this.leadTime.equals(other.getLeadTime()))) &&
            ((this.presentation==null && other.getPresentation()==null) || 
             (this.presentation!=null &&
              this.presentation.equals(other.getPresentation()))) &&
            ((this.certification==null && other.getCertification()==null) || 
             (this.certification!=null &&
              this.certification.equals(other.getCertification()))) &&
			  ((this.plantProcess==null && other.getProPlanta()==null) || 
             (this.plantProcess!=null &&
              this.plantProcess.equals(other.getProPlanta()))) &&
            ((this.elongationL==null && other.getElongationL()==null) || 
             (this.elongationL!=null &&
              this.elongationL.equals(other.getElongationL()))) &&
            ((this.elongationW==null && other.getElongationW()==null) || 
             (this.elongationW!=null &&
              this.elongationW.equals(other.getElongationW()))) &&
            ((this.shrinkageL==null && other.getShrinkageL()==null) || 
             (this.shrinkageL!=null &&
              this.shrinkageL.equals(other.getShrinkageL()))) &&
            ((this.shrinkageW==null && other.getShrinkageW()==null) || 
             (this.shrinkageW!=null &&
              this.shrinkageW.equals(other.getShrinkageW()))) &&
            ((this.fiberType==null && other.getFiberType()==null) || 
             (this.fiberType!=null &&
              this.fiberType.equals(other.getFiberType()))) &&
            ((this.flatKnitSubtype==null && other.getFlatKnitSubtype()==null) || 
             (this.flatKnitSubtype!=null &&
              this.flatKnitSubtype.equals(other.getFlatKnitSubtype()))) &&
            ((this.category==null && other.getCategory()==null) || 
             (this.category!=null &&
              this.category.equals(other.getCategory()))) &&
            ((this.codeSap==null && other.getCodeSap()==null) || 
             (this.codeSap!=null &&
              this.codeSap.equals(other.getCodeSap()))) &&
            ((this.regInfo==null && other.getRegInfo()==null) || 
             (this.regInfo!=null &&
              java.util.Arrays.equals(this.regInfo, other.getRegInfo())));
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
        if (getMaterialType() != null) {
            _hashCode += getMaterialType().hashCode();
        }
        if (getEventType() != null) {
            _hashCode += getEventType().hashCode();
        }
        if (getMaterialID() != null) {
            _hashCode += getMaterialID().hashCode();
        }
        if (getName() != null) {
            _hashCode += getName().hashCode();
        }
        if (getStatus() != null) {
            _hashCode += getStatus().hashCode();
        }
		if (getOutSourced() != null) {
            _hashCode += getOutSourced().hashCode();
        }
        if (getBrand() != null) {
            _hashCode += getBrand().hashCode();
        }
        if (getSourcing() != null) {
            _hashCode += getSourcing().hashCode();
        }
        if (getMaterialUOM() != null) {
            _hashCode += getMaterialUOM().hashCode();
        }
        if (getProductEndUse() != null) {
            _hashCode += getProductEndUse().hashCode();
        }
        if (getProcurementUOM() != null) {
            _hashCode += getProcurementUOM().hashCode();
        }
        if (getReferencNo() != null) {
            _hashCode += getReferencNo().hashCode();
        }
        if (getDescription() != null) {
            _hashCode += getDescription().hashCode();
        }
        if (getMaterialSupplierRef() != null) {
            _hashCode += getMaterialSupplierRef().hashCode();
        }
        if (getPrice() != null) {
            _hashCode += getPrice().hashCode();
        }
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        if (getFinish() != null) {
            _hashCode += getFinish().hashCode();
        }
        if (getFiberContent() != null) {
            _hashCode += getFiberContent().hashCode();
        }
        if (getStructure() != null) {
            _hashCode += getStructure().hashCode();
        }
        if (getYarn_Count_Size() != null) {
            _hashCode += getYarn_Count_Size().hashCode();
        }
        if (getWeight() != null) {
            _hashCode += getWeight().hashCode();
        }
        if (getWidthUOM() != null) {
            _hashCode += getWidthUOM().hashCode();
        }
        if (getWeightUOM() != null) {
            _hashCode += getWeightUOM().hashCode();
        }
        if (getWidth() != null) {
            _hashCode += getWidth().hashCode();
        }
        if (getKnitCharacteristic() != null) {
            _hashCode += getKnitCharacteristic().hashCode();
        }
        if (getKnitSubtype() != null) {
            _hashCode += getKnitSubtype().hashCode();
        }
        if (getWalesxCoarseperinch() != null) {
            _hashCode += getWalesxCoarseperinch().hashCode();
        }
        if (getShrinkage() != null) {
            _hashCode += getShrinkage().hashCode();
        }
        if (getElongation() != null) {
            _hashCode += getElongation().hashCode();
        }
        if (getDiameter() != null) {
            _hashCode += getDiameter().hashCode();
        }
        if (getUtilLote() != null) {
            _hashCode += getUtilLote().hashCode();
        }
        if (getClient() != null) {
            _hashCode += getClient().hashCode();
        }
        if (getWarpxWeftCount() != null) {
            _hashCode += getWarpxWeftCount().hashCode();
        }
        if (getPicksCount() != null) {
            _hashCode += getPicksCount().hashCode();
        }
        if (getThickness() != null) {
            _hashCode += getThickness().hashCode();
        }
        if (getEmbossing() != null) {
            _hashCode += getEmbossing().hashCode();
        }
        if (getOrigin() != null) {
            _hashCode += getOrigin().hashCode();
        }
        if (getContent() != null) {
            _hashCode += getContent().hashCode();
        }
        if (getSize() != null) {
            _hashCode += getSize().hashCode();
        }
        if (getSubtype() != null) {
            _hashCode += getSubtype().hashCode();
        }
        if (getNoofholes() != null) {
            _hashCode += getNoofholes().hashCode();
        }
        if (getDimension() != null) {
            _hashCode += getDimension().hashCode();
        }
        if (getThreadType() != null) {
            _hashCode += getThreadType().hashCode();
        }
        if (getNoofstitches() != null) {
            _hashCode += getNoofstitches().hashCode();
        }
        if (getThreadContent() != null) {
            _hashCode += getThreadContent().hashCode();
        }
        if (getComment() != null) {
            _hashCode += getComment().hashCode();
        }
        if (getWarningInstructions() != null) {
            _hashCode += getWarningInstructions().hashCode();
        }
        if (getReferencenumber() != null) {
            _hashCode += getReferencenumber().hashCode();
        }
        if (getConstruction() != null) {
            _hashCode += getConstruction().hashCode();
        }
        if (getGSM() != null) {
            _hashCode += getGSM().hashCode();
        }
        if (getYarnQuality() != null) {
            _hashCode += getYarnQuality().hashCode();
        }
        if (getYarnCount() != null) {
            _hashCode += getYarnCount().hashCode();
        }
        if (getYarnType() != null) {
            _hashCode += getYarnType().hashCode();
        }
        if (getUnitCount() != null) {
            _hashCode += getUnitCount().hashCode();
        }
        if (getTPI() != null) {
            _hashCode += getTPI().hashCode();
        }
        if (getTwist() != null) {
            _hashCode += getTwist().hashCode();
        }
        if (getNoofFilaments() != null) {
            _hashCode += getNoofFilaments().hashCode();
        }
        if (getNoofEnds() != null) {
            _hashCode += getNoofEnds().hashCode();
        }
        if (getVendorId() != null) {
            _hashCode += getVendorId().hashCode();
        }
        if (getYarnSubtype() != null) {
            _hashCode += getYarnSubtype().hashCode();
        }
        if (getGauge() != null) {
            _hashCode += getGauge().hashCode();
        }
        if (getCentro() != null) {
            _hashCode += getCentro().hashCode();
        }
        if (getProductType() != null) {
            _hashCode += getProductType().hashCode();
        }
        if (getProductSubGroup() != null) {
            _hashCode += getProductSubGroup().hashCode();
        }
        if (getArticleGroup() != null) {
            _hashCode += getArticleGroup().hashCode();
        }
        if (getGrupoMateriales3() != null) {
            _hashCode += getGrupoMateriales3().hashCode();
        }
        if (getCategoriaValoracion() != null) {
            _hashCode += getCategoriaValoracion().hashCode();
        }
        if (getUnidadAlternativa() != null) {
            _hashCode += getUnidadAlternativa().hashCode();
        }
        if (getConversion() != null) {
            _hashCode += getConversion().hashCode();
        }
        if (getTextoPedido() != null) {
            _hashCode += getTextoPedido().hashCode();
        }
        if (getSistema_origen() != null) {
            _hashCode += getSistema_origen().hashCode();
        }
        if (getIdentificador_sp() != null) {
            _hashCode += getIdentificador_sp().hashCode();
        }
        if (getBase() != null) {
            _hashCode += getBase().hashCode();
        }
		if (getConvFactor() != null) {
            _hashCode += getConvFactor().hashCode();
        }
		if (getUnidadAlternativa2() != null) {
            _hashCode += getUnidadAlternativa2().hashCode();
        }
        if (getLines() != null) {
            _hashCode += getLines().hashCode();
        }
        if (getPositions() != null) {
            _hashCode += getPositions().hashCode();
        }
        if (getCharacteristic() != null) {
            _hashCode += getCharacteristic().hashCode();
        }
        if (getConsumption() != null) {
            _hashCode += getConsumption().hashCode();
        }
        if (getLength() != null) {
            _hashCode += getLength().hashCode();
        }
        if (getLeadTime() != null) {
            _hashCode += getLeadTime().hashCode();
        }
        if (getPresentation() != null) {
            _hashCode += getPresentation().hashCode();
        }
        if (getCertification() != null) {
            _hashCode += getCertification().hashCode();
        }
		if (getProPlanta() != null) {
            _hashCode += getProPlanta().hashCode();
        }
        if (getElongationL() != null) {
            _hashCode += getElongationL().hashCode();
        }
        if (getElongationW() != null) {
            _hashCode += getElongationW().hashCode();
        }
        if (getShrinkageL() != null) {
            _hashCode += getShrinkageL().hashCode();
        }
        if (getShrinkageW() != null) {
            _hashCode += getShrinkageW().hashCode();
        }
        if (getFiberType() != null) {
            _hashCode += getFiberType().hashCode();
        }
        if (getFlatKnitSubtype() != null) {
            _hashCode += getFlatKnitSubtype().hashCode();
        }
        if (getCategory() != null) {
            _hashCode += getCategory().hashCode();
        }
        if (getCodeSap() != null) {
            _hashCode += getCodeSap().hashCode();
        }
        if (getRegInfo() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRegInfo());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRegInfo(), i);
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
        new org.apache.axis.description.TypeDesc(PLMMaterialRow.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:crystal:flexplm:maestros", ">PLMMaterial>row"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transactionId");
        elemField.setXmlName(new javax.xml.namespace.QName("", "TransactionId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("materialType");
        elemField.setXmlName(new javax.xml.namespace.QName("", "MaterialType"));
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
        elemField.setFieldName("materialID");
        elemField.setXmlName(new javax.xml.namespace.QName("", "MaterialID"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("name");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Name"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("status");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Status"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
		elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("outSourced");
        elemField.setXmlName(new javax.xml.namespace.QName("", "OutSourced"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("brand");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Brand"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("sourcing");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Sourcing"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("materialUOM");
        elemField.setXmlName(new javax.xml.namespace.QName("", "MaterialUOM"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("productEndUse");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ProductEndUse"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("procurementUOM");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ProcurementUOM"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("referencNo");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ReferencNo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("description");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Description"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("materialSupplierRef");
        elemField.setXmlName(new javax.xml.namespace.QName("", "MaterialSupplierRef"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("price");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Price"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("type");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Type"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("finish");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Finish"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("fiberContent");
        elemField.setXmlName(new javax.xml.namespace.QName("", "FiberContent"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("structure");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Structure"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("yarn_Count_Size");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Yarn_Count_Size"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("weight");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Weight"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("widthUOM");
        elemField.setXmlName(new javax.xml.namespace.QName("", "WidthUOM"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("weightUOM");
        elemField.setXmlName(new javax.xml.namespace.QName("", "WeightUOM"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("width");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Width"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("knitCharacteristic");
        elemField.setXmlName(new javax.xml.namespace.QName("", "KnitCharacteristic"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("knitSubtype");
        elemField.setXmlName(new javax.xml.namespace.QName("", "KnitSubtype"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("walesxCoarseperinch");
        elemField.setXmlName(new javax.xml.namespace.QName("", "WalesxCoarseperinch"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("shrinkage");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Shrinkage"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("elongation");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Elongation"));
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
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("utilLote");
        elemField.setXmlName(new javax.xml.namespace.QName("", "UtilLote"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField); 
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("client");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Client"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("warpxWeftCount");
        elemField.setXmlName(new javax.xml.namespace.QName("", "WarpxWeftCount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("picksCount");
        elemField.setXmlName(new javax.xml.namespace.QName("", "PicksCount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("thickness");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Thickness"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("embossing");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Embossing"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("origin");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Origin"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("content");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Content"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("size");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Size"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("subtype");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Subtype"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("noofholes");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Noofholes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("dimension");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Dimension"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("threadType");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ThreadType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("noofstitches");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Noofstitches"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("threadContent");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ThreadContent"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("comment");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Comment"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("warningInstructions");
        elemField.setXmlName(new javax.xml.namespace.QName("", "WarningInstructions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("referencenumber");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Referencenumber"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("construction");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Construction"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("GSM");
        elemField.setXmlName(new javax.xml.namespace.QName("", "GSM"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("yarnQuality");
        elemField.setXmlName(new javax.xml.namespace.QName("", "YarnQuality"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("yarnCount");
        elemField.setXmlName(new javax.xml.namespace.QName("", "YarnCount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("yarnType");
        elemField.setXmlName(new javax.xml.namespace.QName("", "YarnType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("unitCount");
        elemField.setXmlName(new javax.xml.namespace.QName("", "UnitCount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("TPI");
        elemField.setXmlName(new javax.xml.namespace.QName("", "TPI"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("twist");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Twist"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("noofFilaments");
        elemField.setXmlName(new javax.xml.namespace.QName("", "NoofFilaments"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("noofEnds");
        elemField.setXmlName(new javax.xml.namespace.QName("", "NoofEnds"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("vendorId");
        elemField.setXmlName(new javax.xml.namespace.QName("", "VendorId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("yarnSubtype");
        elemField.setXmlName(new javax.xml.namespace.QName("", "YarnSubtype"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("gauge");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Gauge"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("centro");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Centro"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("productType");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ProductType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("productSubGroup");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ProductSubGroup"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("articleGroup");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ArticleGroup"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("grupoMateriales3");
        elemField.setXmlName(new javax.xml.namespace.QName("", "grupoMateriales3"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("categoriaValoracion");
        elemField.setXmlName(new javax.xml.namespace.QName("", "CategoriaValoracion"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("unidadAlternativa");
        elemField.setXmlName(new javax.xml.namespace.QName("", "UnidadAlternativa"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("conversion");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Conversion"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("textoPedido");
        elemField.setXmlName(new javax.xml.namespace.QName("", "TextoPedido"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("sistema_origen");
        elemField.setXmlName(new javax.xml.namespace.QName("", "sistema_origen"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("identificador_sp");
        elemField.setXmlName(new javax.xml.namespace.QName("", "identificador_sp"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("base");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Base"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
		elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("convFactor");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ConvFactor"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
		elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("unidadAlternativa2");
        elemField.setXmlName(new javax.xml.namespace.QName("", "UnidadAlternativa2"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("lines");
        elemField.setXmlName(new javax.xml.namespace.QName("", "lines"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("positions");
        elemField.setXmlName(new javax.xml.namespace.QName("", "positions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("characteristic");
        elemField.setXmlName(new javax.xml.namespace.QName("", "characteristic"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("consumption");
        elemField.setXmlName(new javax.xml.namespace.QName("", "consumption"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("length");
        elemField.setXmlName(new javax.xml.namespace.QName("", "length"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("leadTime");
        elemField.setXmlName(new javax.xml.namespace.QName("", "LeadTime"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("presentation");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Presentation"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
		
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("certification");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Certification"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);		
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("elongationL");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ElongationL"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("elongationW");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ElongationW"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("shrinkageL");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ShrinkageL"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("shrinkageW");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ShrinkageW"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("fiberType");
        elemField.setXmlName(new javax.xml.namespace.QName("", "FiberType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("flatKnitSubtype");
        elemField.setXmlName(new javax.xml.namespace.QName("", "FlatKnitSubtype"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("category");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Category"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("codeSap");
        elemField.setXmlName(new javax.xml.namespace.QName("", "CodeSap"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
		
		elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("plantProcess");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ProPlanta"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
		
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("regInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("", "RegInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:crystal:flexplm:maestros", ">>PLMMaterial>row>RegInfo"));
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
