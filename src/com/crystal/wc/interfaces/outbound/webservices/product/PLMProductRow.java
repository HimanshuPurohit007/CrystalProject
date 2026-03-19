/**
 * PLMProductRow.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.crystal.wc.interfaces.outbound.webservices.product;

public class PLMProductRow  implements java.io.Serializable {
    /* Consecutivo */
    private java.lang.String transactionId;

    /* Grupo de materiales */
    private java.lang.String productTypeHierarchy;

    /* Creacion/Modificacion */
    private java.lang.String eventType;

    /* Grupo de tipos de posición general */
    private java.lang.String itemCatGroup;

    /* ID material */
    private java.lang.String styleCode;

    /* Texto breve del material */
    private java.lang.String styleName;

    /* N/A */
    private java.lang.String styleStatus;

    /* Unidad de medida base */
    private java.lang.String productUOM;

    /* Contextura de la prenda */
    private java.lang.String fit;

    /* Forma de usos */
    private java.lang.String formOfUse;

    /* Colección */
    private java.lang.String collection;

    /* Tipo tejido para los FERT (vista de clasificación por material) */
    private java.lang.String fabricType;

    /* Tema */
    private java.lang.String theme;

    /* Grupo de imputación de material */
    private java.lang.String sector;

    /* Grupo destino */
    private java.lang.String category;

    /* Grupo de materiales 1 */
    private java.lang.String brandExtention;

 /* Grupo de materiales 1 */
    private java.lang.String brand;


    /* Grupo de materiales 2 */
    private java.lang.String business;

    /* Grupo de materiales 4 */
    private java.lang.String use;

    /* Jerarquía 1 */
    private java.lang.String productType;

    /* Grupo de materiales 5 */
    private java.lang.String productCycle;

    /* N/A */
    private java.lang.String sourcingType;

    /* Jerarquía 2 */
    private java.lang.String productSubGroup;

    /* Jerarquía 3 */
    private java.lang.String productCharacteristic;

    /* Ciclo por color */
    private java.lang.String colorCycle;

    /* Código de composición de tejido */
    private java.lang.String productComposition;

    /* Temporada */
    private java.lang.String seasonName;

    /* Tallas asociadas al material */
    private java.lang.String actualSizes;

    /* Nº estad.mcía./Nº cód.importación p.comercio exterior */
    private java.lang.String nandina;

    /* Categoría Prefijada */
    private java.lang.String categoria_Prefijada;

    /* Sector */
    private java.lang.String sector_sap;

    /* Sistema que envía este mensaje */
    private java.lang.String sistema_origen;

    /* Identificador de material en SP */
    private java.lang.String identificador_sp;

    /* Proveedor/Cliente */
    private java.lang.String vendorCustomerRef;

    /* Numero de piezas */
    private java.lang.String noOfPieces;

    private java.lang.String isProductSet;

    /* Descripcion */
    private java.lang.String description;

    private java.lang.String careWashInstructions;

    private java.lang.String isSpecial;

    private java.lang.String leadTime;

    private java.lang.String targetRetailPriceForCostsheet;

    private java.lang.String targetRetailPrice;

    private java.lang.String targetCost;

    private java.lang.String styleVolume;

    /* Unidad de medida */
    private java.lang.String volumeUOM;

    private java.lang.String actualRetailPrice;

    private java.lang.String actualCost;

    private java.lang.String actualStyleVolume;

    private java.lang.String actualVolumeUOM;

    private java.lang.String country;

    private java.lang.String setQuantity;

    /* N° Pieza fabricante */
    private java.lang.String manufacturerPartNumber;

    /* Material Anterior */
    private java.lang.String previousMaterial;
	
	/* Keywords  */
    private java.lang.String keywords;
    
	/* Destination  */
    private java.lang.String destination;
    
	/* DelicatePackaging  */
    private java.lang.String delicatePackaging;

    /* Descripcion Jerarquia */
    private java.lang.String descripcion_Jerarquia;

    /* Clientes asociados */
    private com.crystal.wc.interfaces.outbound.webservices.product.PLMProductRowClientes[] clientes;

    private com.crystal.wc.interfaces.outbound.webservices.product.PLMProductRowColors[] colors;

    public PLMProductRow() {
    }

    public PLMProductRow(
           java.lang.String transactionId,
           java.lang.String productTypeHierarchy,
           java.lang.String eventType,
           java.lang.String itemCatGroup,
           java.lang.String styleCode,
           java.lang.String styleName,
           java.lang.String styleStatus,
           java.lang.String productUOM,
           java.lang.String fit,
           java.lang.String formOfUse,
           java.lang.String collection,
           java.lang.String fabricType,
           java.lang.String theme,
           java.lang.String sector,
           java.lang.String category,
           java.lang.String brandExtention,
		   java.lang.String brand,
           java.lang.String business,
           java.lang.String use,
           java.lang.String productType,
           java.lang.String productCycle,
           java.lang.String sourcingType,
           java.lang.String productSubGroup,
           java.lang.String productCharacteristic,
           java.lang.String colorCycle,
           java.lang.String productComposition,
           java.lang.String seasonName,
           java.lang.String actualSizes,
           java.lang.String nandina,
           java.lang.String categoria_Prefijada,
           java.lang.String sector_sap,
           java.lang.String sistema_origen,
           java.lang.String identificador_sp,
           java.lang.String vendorCustomerRef,
           java.lang.String noOfPieces,
           java.lang.String isProductSet,
           java.lang.String description,
           java.lang.String careWashInstructions,
           java.lang.String isSpecial,
           java.lang.String leadTime,
           java.lang.String targetRetailPriceForCostsheet,
           java.lang.String targetRetailPrice,
           java.lang.String targetCost,
           java.lang.String styleVolume,
           java.lang.String volumeUOM,
           java.lang.String actualRetailPrice,
           java.lang.String actualCost,
           java.lang.String actualStyleVolume,
           java.lang.String actualVolumeUOM,
           java.lang.String country,
           java.lang.String setQuantity,
           java.lang.String manufacturerPartNumber,
           java.lang.String previousMaterial,
		   java.lang.String keywords,
		   java.lang.String destination,
		   java.lang.String delicatePackaging,
		   
           java.lang.String descripcion_Jerarquia,
           com.crystal.wc.interfaces.outbound.webservices.product.PLMProductRowClientes[] clientes,
           com.crystal.wc.interfaces.outbound.webservices.product.PLMProductRowColors[] colors) {
           this.transactionId = transactionId;
           this.productTypeHierarchy = productTypeHierarchy;
           this.eventType = eventType;
           this.itemCatGroup = itemCatGroup;
           this.styleCode = styleCode;
           this.styleName = styleName;
           this.styleStatus = styleStatus;
           this.productUOM = productUOM;
           this.fit = fit;
           this.formOfUse = formOfUse;
           this.collection = collection;
           this.fabricType = fabricType;
           this.theme = theme;
           this.sector = sector;
           this.category = category;
           this.brandExtention = brandExtention;
		   this.brand = brand;
           this.business = business;
           this.use = use;
           this.productType = productType;
           this.productCycle = productCycle;
           this.sourcingType = sourcingType;
           this.productSubGroup = productSubGroup;
           this.productCharacteristic = productCharacteristic;
           this.colorCycle = colorCycle;
           this.productComposition = productComposition;
           this.seasonName = seasonName;
           this.actualSizes = actualSizes;
           this.nandina = nandina;
           this.categoria_Prefijada = categoria_Prefijada;
           this.sector_sap = sector_sap;
           this.sistema_origen = sistema_origen;
           this.identificador_sp = identificador_sp;
           this.vendorCustomerRef = vendorCustomerRef;
           this.noOfPieces = noOfPieces;
           this.isProductSet = isProductSet;
           this.description = description;
           this.careWashInstructions = careWashInstructions;
           this.isSpecial = isSpecial;
           this.leadTime = leadTime;
           this.targetRetailPriceForCostsheet = targetRetailPriceForCostsheet;
           this.targetRetailPrice = targetRetailPrice;
           this.targetCost = targetCost;
           this.styleVolume = styleVolume;
           this.volumeUOM = volumeUOM;
           this.actualRetailPrice = actualRetailPrice;
           this.actualCost = actualCost;
           this.actualStyleVolume = actualStyleVolume;
           this.actualVolumeUOM = actualVolumeUOM;
           this.country = country;
           this.setQuantity = setQuantity;
           this.manufacturerPartNumber = manufacturerPartNumber;
           this.previousMaterial = previousMaterial;
		   this.keywords = keywords;
		   this.destination = destination; 
		   this.delicatePackaging=delicatePackaging;
           this.descripcion_Jerarquia = descripcion_Jerarquia;
           this.clientes = clientes;
           this.colors = colors;
    }


    /**
     * Gets the transactionId value for this PLMProductRow.
     * 
     * @return transactionId   * Consecutivo
     */
    public java.lang.String getTransactionId() {
        return transactionId;
    }


    /**
     * Sets the transactionId value for this PLMProductRow.
     * 
     * @param transactionId   * Consecutivo
     */
    public void setTransactionId(java.lang.String transactionId) {
        this.transactionId = transactionId;
    }


    /**
     * Gets the productTypeHierarchy value for this PLMProductRow.
     * 
     * @return productTypeHierarchy   * Grupo de materiales
     */
    public java.lang.String getProductTypeHierarchy() {
        return productTypeHierarchy;
    }


    /**
     * Sets the productTypeHierarchy value for this PLMProductRow.
     * 
     * @param productTypeHierarchy   * Grupo de materiales
     */
    public void setProductTypeHierarchy(java.lang.String productTypeHierarchy) {
        this.productTypeHierarchy = productTypeHierarchy;
    }


    /**
     * Gets the eventType value for this PLMProductRow.
     * 
     * @return eventType   * Creacion/Modificacion
     */
    public java.lang.String getEventType() {
        return eventType;
    }


    /**
     * Sets the eventType value for this PLMProductRow.
     * 
     * @param eventType   * Creacion/Modificacion
     */
    public void setEventType(java.lang.String eventType) {
        this.eventType = eventType;
    }


    /**
     * Gets the itemCatGroup value for this PLMProductRow.
     * 
     * @return itemCatGroup   * Grupo de tipos de posición general
     */
    public java.lang.String getItemCatGroup() {
        return itemCatGroup;
    }


    /**
     * Sets the itemCatGroup value for this PLMProductRow.
     * 
     * @param itemCatGroup   * Grupo de tipos de posición general
     */
    public void setItemCatGroup(java.lang.String itemCatGroup) {
        this.itemCatGroup = itemCatGroup;
    }


    /**
     * Gets the styleCode value for this PLMProductRow.
     * 
     * @return styleCode   * ID material
     */
    public java.lang.String getStyleCode() {
        return styleCode;
    }


    /**
     * Sets the styleCode value for this PLMProductRow.
     * 
     * @param styleCode   * ID material
     */
    public void setStyleCode(java.lang.String styleCode) {
        this.styleCode = styleCode;
    }


    /**
     * Gets the styleName value for this PLMProductRow.
     * 
     * @return styleName   * Texto breve del material
     */
    public java.lang.String getStyleName() {
        return styleName;
    }


    /**
     * Sets the styleName value for this PLMProductRow.
     * 
     * @param styleName   * Texto breve del material
     */
    public void setStyleName(java.lang.String styleName) {
        this.styleName = styleName;
    }


    /**
     * Gets the styleStatus value for this PLMProductRow.
     * 
     * @return styleStatus   * N/A
     */
    public java.lang.String getStyleStatus() {
        return styleStatus;
    }


    /**
     * Sets the styleStatus value for this PLMProductRow.
     * 
     * @param styleStatus   * N/A
     */
    public void setStyleStatus(java.lang.String styleStatus) {
        this.styleStatus = styleStatus;
    }


    /**
     * Gets the productUOM value for this PLMProductRow.
     * 
     * @return productUOM   * Unidad de medida base
     */
    public java.lang.String getProductUOM() {
        return productUOM;
    }


    /**
     * Sets the productUOM value for this PLMProductRow.
     * 
     * @param productUOM   * Unidad de medida base
     */
    public void setProductUOM(java.lang.String productUOM) {
        this.productUOM = productUOM;
    }


    /**
     * Gets the fit value for this PLMProductRow.
     * 
     * @return fit   * Contextura de la prenda
     */
    public java.lang.String getFit() {
        return fit;
    }


    /**
     * Sets the fit value for this PLMProductRow.
     * 
     * @param fit   * Contextura de la prenda
     */
    public void setFit(java.lang.String fit) {
        this.fit = fit;
    }


    /**
     * Gets the formOfUse value for this PLMProductRow.
     * 
     * @return formOfUse   * Forma de usos
     */
    public java.lang.String getFormOfUse() {
        return formOfUse;
    }


    /**
     * Sets the formOfUse value for this PLMProductRow.
     * 
     * @param formOfUse   * Forma de usos
     */
    public void setFormOfUse(java.lang.String formOfUse) {
        this.formOfUse = formOfUse;
    }


    /**
     * Gets the collection value for this PLMProductRow.
     * 
     * @return collection   * Colección
     */
    public java.lang.String getCollection() {
        return collection;
    }


    /**
     * Sets the collection value for this PLMProductRow.
     * 
     * @param collection   * Colección
     */
    public void setCollection(java.lang.String collection) {
        this.collection = collection;
    }


    /**
     * Gets the fabricType value for this PLMProductRow.
     * 
     * @return fabricType   * Tipo tejido para los FERT (vista de clasificación por material)
     */
    public java.lang.String getFabricType() {
        return fabricType;
    }


    /**
     * Sets the fabricType value for this PLMProductRow.
     * 
     * @param fabricType   * Tipo tejido para los FERT (vista de clasificación por material)
     */
    public void setFabricType(java.lang.String fabricType) {
        this.fabricType = fabricType;
    }


    /**
     * Gets the theme value for this PLMProductRow.
     * 
     * @return theme   * Tema
     */
    public java.lang.String getTheme() {
        return theme;
    }


    /**
     * Sets the theme value for this PLMProductRow.
     * 
     * @param theme   * Tema
     */
    public void setTheme(java.lang.String theme) {
        this.theme = theme;
    }


    /**
     * Gets the sector value for this PLMProductRow.
     * 
     * @return sector   * Grupo de imputación de material
     */
    public java.lang.String getSector() {
        return sector;
    }


    /**
     * Sets the sector value for this PLMProductRow.
     * 
     * @param sector   * Grupo de imputación de material
     */
    public void setSector(java.lang.String sector) {
        this.sector = sector;
    }


    /**
     * Gets the category value for this PLMProductRow.
     * 
     * @return category   * Grupo destino
     */
    public java.lang.String getCategory() {
        return category;
    }


    /**
     * Sets the category value for this PLMProductRow.
     * 
     * @param category   * Grupo destino
     */
    public void setCategory(java.lang.String category) {
        this.category = category;
    }


    /**
     * Gets the brandExtention value for this PLMProductRow.
     * 
     * @return brandExtention   * Grupo de materiales 1
     */
    public java.lang.String getBrandExtention() {
        return brandExtention;
    }


    /**
     * Sets the brandExtention value for this PLMProductRow.
     * 
     * @param brandExtention   * Grupo de materiales 1
     */
    public void setBrandExtention(java.lang.String brandExtention) {
        this.brandExtention = brandExtention;
    }
	
	
	  /**
     * Gets the brand value for this PLMProductRow.
     * 
     * @return brand  * Grupo de materiales 1
     */
    public java.lang.String getBrand() {
        return brand;
    }


    /**
     * Sets the brand value for this PLMProductRow.
     * 
     * @param brand   * Grupo de materiales 1
     */
    public void setBrand(java.lang.String brand) {
        this.brand = brand;
    }


    /**
     * Gets the business value for this PLMProductRow.
     * 
     * @return business   * Grupo de materiales 2
     */
    public java.lang.String getBusiness() {
        return business;
    }


    /**
     * Sets the business value for this PLMProductRow.
     * 
     * @param business   * Grupo de materiales 2
     */
    public void setBusiness(java.lang.String business) {
        this.business = business;
    }


    /**
     * Gets the use value for this PLMProductRow.
     * 
     * @return use   * Grupo de materiales 4
     */
    public java.lang.String getUse() {
        return use;
    }


    /**
     * Sets the use value for this PLMProductRow.
     * 
     * @param use   * Grupo de materiales 4
     */
    public void setUse(java.lang.String use) {
        this.use = use;
    }


    /**
     * Gets the productType value for this PLMProductRow.
     * 
     * @return productType   * Jerarquía 1
     */
    public java.lang.String getProductType() {
        return productType;
    }


    /**
     * Sets the productType value for this PLMProductRow.
     * 
     * @param productType   * Jerarquía 1
     */
    public void setProductType(java.lang.String productType) {
        this.productType = productType;
    }


    /**
     * Gets the productCycle value for this PLMProductRow.
     * 
     * @return productCycle   * Grupo de materiales 5
     */
    public java.lang.String getProductCycle() {
        return productCycle;
    }


    /**
     * Sets the productCycle value for this PLMProductRow.
     * 
     * @param productCycle   * Grupo de materiales 5
     */
    public void setProductCycle(java.lang.String productCycle) {
        this.productCycle = productCycle;
    }


    /**
     * Gets the sourcingType value for this PLMProductRow.
     * 
     * @return sourcingType   * N/A
     */
    public java.lang.String getSourcingType() {
        return sourcingType;
    }


    /**
     * Sets the sourcingType value for this PLMProductRow.
     * 
     * @param sourcingType   * N/A
     */
    public void setSourcingType(java.lang.String sourcingType) {
        this.sourcingType = sourcingType;
    }


    /**
     * Gets the productSubGroup value for this PLMProductRow.
     * 
     * @return productSubGroup   * Jerarquía 2
     */
    public java.lang.String getProductSubGroup() {
        return productSubGroup;
    }


    /**
     * Sets the productSubGroup value for this PLMProductRow.
     * 
     * @param productSubGroup   * Jerarquía 2
     */
    public void setProductSubGroup(java.lang.String productSubGroup) {
        this.productSubGroup = productSubGroup;
    }


    /**
     * Gets the productCharacteristic value for this PLMProductRow.
     * 
     * @return productCharacteristic   * Jerarquía 3
     */
    public java.lang.String getProductCharacteristic() {
        return productCharacteristic;
    }


    /**
     * Sets the productCharacteristic value for this PLMProductRow.
     * 
     * @param productCharacteristic   * Jerarquía 3
     */
    public void setProductCharacteristic(java.lang.String productCharacteristic) {
        this.productCharacteristic = productCharacteristic;
    }


    /**
     * Gets the colorCycle value for this PLMProductRow.
     * 
     * @return colorCycle   * Ciclo por color
     */
    public java.lang.String getColorCycle() {
        return colorCycle;
    }


    /**
     * Sets the colorCycle value for this PLMProductRow.
     * 
     * @param colorCycle   * Ciclo por color
     */
    public void setColorCycle(java.lang.String colorCycle) {
        this.colorCycle = colorCycle;
    }


    /**
     * Gets the productComposition value for this PLMProductRow.
     * 
     * @return productComposition   * Código de composición de tejido
     */
    public java.lang.String getProductComposition() {
        return productComposition;
    }


    /**
     * Sets the productComposition value for this PLMProductRow.
     * 
     * @param productComposition   * Código de composición de tejido
     */
    public void setProductComposition(java.lang.String productComposition) {
        this.productComposition = productComposition;
    }


    /**
     * Gets the seasonName value for this PLMProductRow.
     * 
     * @return seasonName   * Temporada
     */
    public java.lang.String getSeasonName() {
        return seasonName;
    }


    /**
     * Sets the seasonName value for this PLMProductRow.
     * 
     * @param seasonName   * Temporada
     */
    public void setSeasonName(java.lang.String seasonName) {
        this.seasonName = seasonName;
    }


    /**
     * Gets the actualSizes value for this PLMProductRow.
     * 
     * @return actualSizes   * Tallas asociadas al material
     */
    public java.lang.String getActualSizes() {
        return actualSizes;
    }


    /**
     * Sets the actualSizes value for this PLMProductRow.
     * 
     * @param actualSizes   * Tallas asociadas al material
     */
    public void setActualSizes(java.lang.String actualSizes) {
        this.actualSizes = actualSizes;
    }


    /**
     * Gets the nandina value for this PLMProductRow.
     * 
     * @return nandina   * Nº estad.mcía./Nº cód.importación p.comercio exterior
     */
    public java.lang.String getNandina() {
        return nandina;
    }


    /**
     * Sets the nandina value for this PLMProductRow.
     * 
     * @param nandina   * Nº estad.mcía./Nº cód.importación p.comercio exterior
     */
    public void setNandina(java.lang.String nandina) {
        this.nandina = nandina;
    }


    /**
     * Gets the categoria_Prefijada value for this PLMProductRow.
     * 
     * @return categoria_Prefijada   * Categoría Prefijada
     */
    public java.lang.String getCategoria_Prefijada() {
        return categoria_Prefijada;
    }


    /**
     * Sets the categoria_Prefijada value for this PLMProductRow.
     * 
     * @param categoria_Prefijada   * Categoría Prefijada
     */
    public void setCategoria_Prefijada(java.lang.String categoria_Prefijada) {
        this.categoria_Prefijada = categoria_Prefijada;
    }


    /**
     * Gets the sector_sap value for this PLMProductRow.
     * 
     * @return sector_sap   * Sector
     */
    public java.lang.String getSector_sap() {
        return sector_sap;
    }


    /**
     * Sets the sector_sap value for this PLMProductRow.
     * 
     * @param sector_sap   * Sector
     */
    public void setSector_sap(java.lang.String sector_sap) {
        this.sector_sap = sector_sap;
    }


    /**
     * Gets the sistema_origen value for this PLMProductRow.
     * 
     * @return sistema_origen   * Sistema que envía este mensaje
     */
    public java.lang.String getSistema_origen() {
        return sistema_origen;
    }


    /**
     * Sets the sistema_origen value for this PLMProductRow.
     * 
     * @param sistema_origen   * Sistema que envía este mensaje
     */
    public void setSistema_origen(java.lang.String sistema_origen) {
        this.sistema_origen = sistema_origen;
    }


    /**
     * Gets the identificador_sp value for this PLMProductRow.
     * 
     * @return identificador_sp   * Identificador de material en SP
     */
    public java.lang.String getIdentificador_sp() {
        return identificador_sp;
    }


    /**
     * Sets the identificador_sp value for this PLMProductRow.
     * 
     * @param identificador_sp   * Identificador de material en SP
     */
    public void setIdentificador_sp(java.lang.String identificador_sp) {
        this.identificador_sp = identificador_sp;
    }


    /**
     * Gets the vendorCustomerRef value for this PLMProductRow.
     * 
     * @return vendorCustomerRef   * Proveedor/Cliente
     */
    public java.lang.String getVendorCustomerRef() {
        return vendorCustomerRef;
    }


    /**
     * Sets the vendorCustomerRef value for this PLMProductRow.
     * 
     * @param vendorCustomerRef   * Proveedor/Cliente
     */
    public void setVendorCustomerRef(java.lang.String vendorCustomerRef) {
        this.vendorCustomerRef = vendorCustomerRef;
    }


    /**
     * Gets the noOfPieces value for this PLMProductRow.
     * 
     * @return noOfPieces   * Numero de piezas
     */
    public java.lang.String getNoOfPieces() {
        return noOfPieces;
    }


    /**
     * Sets the noOfPieces value for this PLMProductRow.
     * 
     * @param noOfPieces   * Numero de piezas
     */
    public void setNoOfPieces(java.lang.String noOfPieces) {
        this.noOfPieces = noOfPieces;
    }


    /**
     * Gets the isProductSet value for this PLMProductRow.
     * 
     * @return isProductSet
     */
    public java.lang.String getIsProductSet() {
        return isProductSet;
    }


    /**
     * Sets the isProductSet value for this PLMProductRow.
     * 
     * @param isProductSet
     */
    public void setIsProductSet(java.lang.String isProductSet) {
        this.isProductSet = isProductSet;
    }


    /**
     * Gets the description value for this PLMProductRow.
     * 
     * @return description   * Descripcion
     */
    public java.lang.String getDescription() {
        return description;
    }


    /**
     * Sets the description value for this PLMProductRow.
     * 
     * @param description   * Descripcion
     */
    public void setDescription(java.lang.String description) {
        this.description = description;
    }


    /**
     * Gets the careWashInstructions value for this PLMProductRow.
     * 
     * @return careWashInstructions
     */
    public java.lang.String getCareWashInstructions() {
        return careWashInstructions;
    }


    /**
     * Sets the careWashInstructions value for this PLMProductRow.
     * 
     * @param careWashInstructions
     */
    public void setCareWashInstructions(java.lang.String careWashInstructions) {
        this.careWashInstructions = careWashInstructions;
    }


    /**
     * Gets the isSpecial value for this PLMProductRow.
     * 
     * @return isSpecial
     */
    public java.lang.String getIsSpecial() {
        return isSpecial;
    }


    /**
     * Sets the isSpecial value for this PLMProductRow.
     * 
     * @param isSpecial
     */
    public void setIsSpecial(java.lang.String isSpecial) {
        this.isSpecial = isSpecial;
    }


    /**
     * Gets the leadTime value for this PLMProductRow.
     * 
     * @return leadTime
     */
    public java.lang.String getLeadTime() {
        return leadTime;
    }


    /**
     * Sets the leadTime value for this PLMProductRow.
     * 
     * @param leadTime
     */
    public void setLeadTime(java.lang.String leadTime) {
        this.leadTime = leadTime;
    }


    /**
     * Gets the targetRetailPriceForCostsheet value for this PLMProductRow.
     * 
     * @return targetRetailPriceForCostsheet
     */
    public java.lang.String getTargetRetailPriceForCostsheet() {
        return targetRetailPriceForCostsheet;
    }


    /**
     * Sets the targetRetailPriceForCostsheet value for this PLMProductRow.
     * 
     * @param targetRetailPriceForCostsheet
     */
    public void setTargetRetailPriceForCostsheet(java.lang.String targetRetailPriceForCostsheet) {
        this.targetRetailPriceForCostsheet = targetRetailPriceForCostsheet;
    }


    /**
     * Gets the targetRetailPrice value for this PLMProductRow.
     * 
     * @return targetRetailPrice
     */
    public java.lang.String getTargetRetailPrice() {
        return targetRetailPrice;
    }


    /**
     * Sets the targetRetailPrice value for this PLMProductRow.
     * 
     * @param targetRetailPrice
     */
    public void setTargetRetailPrice(java.lang.String targetRetailPrice) {
        this.targetRetailPrice = targetRetailPrice;
    }


    /**
     * Gets the targetCost value for this PLMProductRow.
     * 
     * @return targetCost
     */
    public java.lang.String getTargetCost() {
        return targetCost;
    }


    /**
     * Sets the targetCost value for this PLMProductRow.
     * 
     * @param targetCost
     */
    public void setTargetCost(java.lang.String targetCost) {
        this.targetCost = targetCost;
    }


    /**
     * Gets the styleVolume value for this PLMProductRow.
     * 
     * @return styleVolume
     */
    public java.lang.String getStyleVolume() {
        return styleVolume;
    }


    /**
     * Sets the styleVolume value for this PLMProductRow.
     * 
     * @param styleVolume
     */
    public void setStyleVolume(java.lang.String styleVolume) {
        this.styleVolume = styleVolume;
    }


    /**
     * Gets the volumeUOM value for this PLMProductRow.
     * 
     * @return volumeUOM   * Unidad de medida
     */
    public java.lang.String getVolumeUOM() {
        return volumeUOM;
    }


    /**
     * Sets the volumeUOM value for this PLMProductRow.
     * 
     * @param volumeUOM   * Unidad de medida
     */
    public void setVolumeUOM(java.lang.String volumeUOM) {
        this.volumeUOM = volumeUOM;
    }


    /**
     * Gets the actualRetailPrice value for this PLMProductRow.
     * 
     * @return actualRetailPrice
     */
    public java.lang.String getActualRetailPrice() {
        return actualRetailPrice;
    }


    /**
     * Sets the actualRetailPrice value for this PLMProductRow.
     * 
     * @param actualRetailPrice
     */
    public void setActualRetailPrice(java.lang.String actualRetailPrice) {
        this.actualRetailPrice = actualRetailPrice;
    }


    /**
     * Gets the actualCost value for this PLMProductRow.
     * 
     * @return actualCost
     */
    public java.lang.String getActualCost() {
        return actualCost;
    }


    /**
     * Sets the actualCost value for this PLMProductRow.
     * 
     * @param actualCost
     */
    public void setActualCost(java.lang.String actualCost) {
        this.actualCost = actualCost;
    }


    /**
     * Gets the actualStyleVolume value for this PLMProductRow.
     * 
     * @return actualStyleVolume
     */
    public java.lang.String getActualStyleVolume() {
        return actualStyleVolume;
    }


    /**
     * Sets the actualStyleVolume value for this PLMProductRow.
     * 
     * @param actualStyleVolume
     */
    public void setActualStyleVolume(java.lang.String actualStyleVolume) {
        this.actualStyleVolume = actualStyleVolume;
    }


    /**
     * Gets the actualVolumeUOM value for this PLMProductRow.
     * 
     * @return actualVolumeUOM
     */
    public java.lang.String getActualVolumeUOM() {
        return actualVolumeUOM;
    }


    /**
     * Sets the actualVolumeUOM value for this PLMProductRow.
     * 
     * @param actualVolumeUOM
     */
    public void setActualVolumeUOM(java.lang.String actualVolumeUOM) {
        this.actualVolumeUOM = actualVolumeUOM;
    }


    /**
     * Gets the country value for this PLMProductRow.
     * 
     * @return country
     */
    public java.lang.String getCountry() {
        return country;
    }


    /**
     * Sets the country value for this PLMProductRow.
     * 
     * @param country
     */
    public void setCountry(java.lang.String country) {
        this.country = country;
    }


    /**
     * Gets the setQuantity value for this PLMProductRow.
     * 
     * @return setQuantity
     */
    public java.lang.String getSetQuantity() {
        return setQuantity;
    }


    /**
     * Sets the setQuantity value for this PLMProductRow.
     * 
     * @param setQuantity
     */
    public void setSetQuantity(java.lang.String setQuantity) {
        this.setQuantity = setQuantity;
    }


    /**
     * Gets the manufacturerPartNumber value for this PLMProductRow.
     * 
     * @return manufacturerPartNumber   * N° Pieza fabricante
     */
    public java.lang.String getManufacturerPartNumber() {
        return manufacturerPartNumber;
    }


    /**
     * Sets the manufacturerPartNumber value for this PLMProductRow.
     * 
     * @param manufacturerPartNumber   * N° Pieza fabricante
     */
    public void setManufacturerPartNumber(java.lang.String manufacturerPartNumber) {
        this.manufacturerPartNumber = manufacturerPartNumber;
    }


    /**
     * Gets the previousMaterial value for this PLMProductRow.
     * 
     * @return previousMaterial   * Material Anterior
     */
    public java.lang.String getPreviousMaterial() {
        return previousMaterial;
    }


    /**
     * Sets the previousMaterial value for this PLMProductRow.
     * 
     * @param previousMaterial   * Material Anterior
     */
    public void setPreviousMaterial(java.lang.String previousMaterial) {
        this.previousMaterial = previousMaterial;
    }

	 /**
     * Gets the keywords value for this PLMProductRow.
     * 
     * @return keywords   * Material Anterior
     */
    public java.lang.String getKeywords() {
        return keywords;
    }
    
    /**
     * Sets the keywords value for this PLMProductRow.
     * 
     * @param keywords   * Material Anterior
     */
    public void setKeywords(java.lang.String keywords) {
        this.keywords = keywords;
    }

	 /**
     * Gets the destination value for this PLMProductRow.
     * 
     * @return destination   * Product Anterior
     */
    public java.lang.String getDestination() {
        return destination;
    }

    /**
     * Sets the destination value for this PLMProductRow.
     * 
     * @param destination   * Product 
     */
    public void setDestination(java.lang.String destination) {
        this.destination = destination;
    }

	 /**
     * Gets the delicatePackaging value for this PLMProductRow.
     * 
     * @return delicatePackaging   * Product Anterior
     */
    public java.lang.String getDelicatePackaging() {
        return delicatePackaging;
    }

    /**
     * Sets the delicatePackaging value for this PLMProductRow.
     * 
     * @param delicatePackaging   * Product 
     */
    public void setDelicatePackaging(java.lang.String delicatePackaging) {
        this.delicatePackaging = delicatePackaging;
    }

    /**
     * Gets the descripcion_Jerarquia value for this PLMProductRow.
     * 
     * @return descripcion_Jerarquia   * Descripcion Jerarquia
     */
    public java.lang.String getDescripcion_Jerarquia() {
        return descripcion_Jerarquia;
    }


    /**
     * Sets the descripcion_Jerarquia value for this PLMProductRow.
     * 
     * @param descripcion_Jerarquia   * Descripcion Jerarquia
     */
    public void setDescripcion_Jerarquia(java.lang.String descripcion_Jerarquia) {
        this.descripcion_Jerarquia = descripcion_Jerarquia;
    }


    /**
     * Gets the clientes value for this PLMProductRow.
     * 
     * @return clientes   * Clientes asociados
     */
    public com.crystal.wc.interfaces.outbound.webservices.product.PLMProductRowClientes[] getClientes() {
        return clientes;
    }


    /**
     * Sets the clientes value for this PLMProductRow.
     * 
     * @param clientes   * Clientes asociados
     */
    public void setClientes(com.crystal.wc.interfaces.outbound.webservices.product.PLMProductRowClientes[] clientes) {
        this.clientes = clientes;
    }

    public com.crystal.wc.interfaces.outbound.webservices.product.PLMProductRowClientes getClientes(int i) {
        return this.clientes[i];
    }

    public void setClientes(int i, com.crystal.wc.interfaces.outbound.webservices.product.PLMProductRowClientes _value) {
        this.clientes[i] = _value;
    }


    /**
     * Gets the colors value for this PLMProductRow.
     * 
     * @return colors
     */
    public com.crystal.wc.interfaces.outbound.webservices.product.PLMProductRowColors[] getColors() {
        return colors;
    }


    /**
     * Sets the colors value for this PLMProductRow.
     * 
     * @param colors
     */
    public void setColors(com.crystal.wc.interfaces.outbound.webservices.product.PLMProductRowColors[] colors) {
        this.colors = colors;
    }

    public com.crystal.wc.interfaces.outbound.webservices.product.PLMProductRowColors getColors(int i) {
        return this.colors[i];
    }

    public void setColors(int i, com.crystal.wc.interfaces.outbound.webservices.product.PLMProductRowColors _value) {
        this.colors[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof PLMProductRow)) return false;
        PLMProductRow other = (PLMProductRow) obj;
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
            ((this.productTypeHierarchy==null && other.getProductTypeHierarchy()==null) || 
             (this.productTypeHierarchy!=null &&
              this.productTypeHierarchy.equals(other.getProductTypeHierarchy()))) &&
            ((this.eventType==null && other.getEventType()==null) || 
             (this.eventType!=null &&
              this.eventType.equals(other.getEventType()))) &&
            ((this.itemCatGroup==null && other.getItemCatGroup()==null) || 
             (this.itemCatGroup!=null &&
              this.itemCatGroup.equals(other.getItemCatGroup()))) &&
            ((this.styleCode==null && other.getStyleCode()==null) || 
             (this.styleCode!=null &&
              this.styleCode.equals(other.getStyleCode()))) &&
            ((this.styleName==null && other.getStyleName()==null) || 
             (this.styleName!=null &&
              this.styleName.equals(other.getStyleName()))) &&
            ((this.styleStatus==null && other.getStyleStatus()==null) || 
             (this.styleStatus!=null &&
              this.styleStatus.equals(other.getStyleStatus()))) &&
            ((this.productUOM==null && other.getProductUOM()==null) || 
             (this.productUOM!=null &&
              this.productUOM.equals(other.getProductUOM()))) &&
            ((this.fit==null && other.getFit()==null) || 
             (this.fit!=null &&
              this.fit.equals(other.getFit()))) &&
            ((this.formOfUse==null && other.getFormOfUse()==null) || 
             (this.formOfUse!=null &&
              this.formOfUse.equals(other.getFormOfUse()))) &&
            ((this.collection==null && other.getCollection()==null) || 
             (this.collection!=null &&
              this.collection.equals(other.getCollection()))) &&
            ((this.fabricType==null && other.getFabricType()==null) || 
             (this.fabricType!=null &&
              this.fabricType.equals(other.getFabricType()))) &&
            ((this.theme==null && other.getTheme()==null) || 
             (this.theme!=null &&
              this.theme.equals(other.getTheme()))) &&
            ((this.sector==null && other.getSector()==null) || 
             (this.sector!=null &&
              this.sector.equals(other.getSector()))) &&
            ((this.category==null && other.getCategory()==null) || 
             (this.category!=null &&
              this.category.equals(other.getCategory()))) &&
            ((this.brandExtention==null && other.getBrandExtention()==null) || 
             (this.brandExtention!=null &&
              this.brandExtention.equals(other.getBrandExtention()))) &&
			  ((this.brand==null && other.getBrand()==null) || 
             (this.brand!=null &&
              this.brand.equals(other.getBrand()))) &&
            
            ((this.business==null && other.getBusiness()==null) || 
             (this.business!=null &&
              this.business.equals(other.getBusiness()))) &&
            ((this.use==null && other.getUse()==null) || 
             (this.use!=null &&
              this.use.equals(other.getUse()))) &&
            ((this.productType==null && other.getProductType()==null) || 
             (this.productType!=null &&
              this.productType.equals(other.getProductType()))) &&
            ((this.productCycle==null && other.getProductCycle()==null) || 
             (this.productCycle!=null &&
              this.productCycle.equals(other.getProductCycle()))) &&
            ((this.sourcingType==null && other.getSourcingType()==null) || 
             (this.sourcingType!=null &&
              this.sourcingType.equals(other.getSourcingType()))) &&
            ((this.productSubGroup==null && other.getProductSubGroup()==null) || 
             (this.productSubGroup!=null &&
              this.productSubGroup.equals(other.getProductSubGroup()))) &&
            ((this.productCharacteristic==null && other.getProductCharacteristic()==null) || 
             (this.productCharacteristic!=null &&
              this.productCharacteristic.equals(other.getProductCharacteristic()))) &&
            ((this.colorCycle==null && other.getColorCycle()==null) || 
             (this.colorCycle!=null &&
              this.colorCycle.equals(other.getColorCycle()))) &&
            ((this.productComposition==null && other.getProductComposition()==null) || 
             (this.productComposition!=null &&
              this.productComposition.equals(other.getProductComposition()))) &&
            ((this.seasonName==null && other.getSeasonName()==null) || 
             (this.seasonName!=null &&
              this.seasonName.equals(other.getSeasonName()))) &&
            ((this.actualSizes==null && other.getActualSizes()==null) || 
             (this.actualSizes!=null &&
              this.actualSizes.equals(other.getActualSizes()))) &&
            ((this.nandina==null && other.getNandina()==null) || 
             (this.nandina!=null &&
              this.nandina.equals(other.getNandina()))) &&
            ((this.categoria_Prefijada==null && other.getCategoria_Prefijada()==null) || 
             (this.categoria_Prefijada!=null &&
              this.categoria_Prefijada.equals(other.getCategoria_Prefijada()))) &&
            ((this.sector_sap==null && other.getSector_sap()==null) || 
             (this.sector_sap!=null &&
              this.sector_sap.equals(other.getSector_sap()))) &&
            ((this.sistema_origen==null && other.getSistema_origen()==null) || 
             (this.sistema_origen!=null &&
              this.sistema_origen.equals(other.getSistema_origen()))) &&
            ((this.identificador_sp==null && other.getIdentificador_sp()==null) || 
             (this.identificador_sp!=null &&
              this.identificador_sp.equals(other.getIdentificador_sp()))) &&
            ((this.vendorCustomerRef==null && other.getVendorCustomerRef()==null) || 
             (this.vendorCustomerRef!=null &&
              this.vendorCustomerRef.equals(other.getVendorCustomerRef()))) &&
            ((this.noOfPieces==null && other.getNoOfPieces()==null) || 
             (this.noOfPieces!=null &&
              this.noOfPieces.equals(other.getNoOfPieces()))) &&
            ((this.isProductSet==null && other.getIsProductSet()==null) || 
             (this.isProductSet!=null &&
              this.isProductSet.equals(other.getIsProductSet()))) &&
            ((this.description==null && other.getDescription()==null) || 
             (this.description!=null &&
              this.description.equals(other.getDescription()))) &&
            ((this.careWashInstructions==null && other.getCareWashInstructions()==null) || 
             (this.careWashInstructions!=null &&
              this.careWashInstructions.equals(other.getCareWashInstructions()))) &&
            ((this.isSpecial==null && other.getIsSpecial()==null) || 
             (this.isSpecial!=null &&
              this.isSpecial.equals(other.getIsSpecial()))) &&
            ((this.leadTime==null && other.getLeadTime()==null) || 
             (this.leadTime!=null &&
              this.leadTime.equals(other.getLeadTime()))) &&
            ((this.targetRetailPriceForCostsheet==null && other.getTargetRetailPriceForCostsheet()==null) || 
             (this.targetRetailPriceForCostsheet!=null &&
              this.targetRetailPriceForCostsheet.equals(other.getTargetRetailPriceForCostsheet()))) &&
            ((this.targetRetailPrice==null && other.getTargetRetailPrice()==null) || 
             (this.targetRetailPrice!=null &&
              this.targetRetailPrice.equals(other.getTargetRetailPrice()))) &&
            ((this.targetCost==null && other.getTargetCost()==null) || 
             (this.targetCost!=null &&
              this.targetCost.equals(other.getTargetCost()))) &&
            ((this.styleVolume==null && other.getStyleVolume()==null) || 
             (this.styleVolume!=null &&
              this.styleVolume.equals(other.getStyleVolume()))) &&
            ((this.volumeUOM==null && other.getVolumeUOM()==null) || 
             (this.volumeUOM!=null &&
              this.volumeUOM.equals(other.getVolumeUOM()))) &&
            ((this.actualRetailPrice==null && other.getActualRetailPrice()==null) || 
             (this.actualRetailPrice!=null &&
              this.actualRetailPrice.equals(other.getActualRetailPrice()))) &&
            ((this.actualCost==null && other.getActualCost()==null) || 
             (this.actualCost!=null &&
              this.actualCost.equals(other.getActualCost()))) &&
            ((this.actualStyleVolume==null && other.getActualStyleVolume()==null) || 
             (this.actualStyleVolume!=null &&
              this.actualStyleVolume.equals(other.getActualStyleVolume()))) &&
            ((this.actualVolumeUOM==null && other.getActualVolumeUOM()==null) || 
             (this.actualVolumeUOM!=null &&
              this.actualVolumeUOM.equals(other.getActualVolumeUOM()))) &&
            ((this.country==null && other.getCountry()==null) || 
             (this.country!=null &&
              this.country.equals(other.getCountry()))) &&
            ((this.setQuantity==null && other.getSetQuantity()==null) || 
             (this.setQuantity!=null &&
              this.setQuantity.equals(other.getSetQuantity()))) &&
            ((this.manufacturerPartNumber==null && other.getManufacturerPartNumber()==null) || 
             (this.manufacturerPartNumber!=null &&
              this.manufacturerPartNumber.equals(other.getManufacturerPartNumber()))) &&
			  
            ((this.previousMaterial==null && other.getPreviousMaterial()==null) || 
             (this.previousMaterial!=null &&
              this.previousMaterial.equals(other.getPreviousMaterial()))) &&
			  
			   ((this.keywords==null && other.getKeywords()==null) || 
             (this.keywords!=null &&
              this.keywords.equals(other.getKeywords()))) &&			   
			   
			   ((this.destination==null && other.getDestination()==null) || 
			 (this.destination!=null &&
			  this.destination.equals(other.getDestination()))) &&
			   
			   ((this.delicatePackaging==null && other.getDelicatePackaging()==null) || 
			 (this.delicatePackaging!=null &&
			  this.delicatePackaging.equals(other.getDelicatePackaging()))) &&
			  
            ((this.descripcion_Jerarquia==null && other.getDescripcion_Jerarquia()==null) || 
             (this.descripcion_Jerarquia!=null &&
              this.descripcion_Jerarquia.equals(other.getDescripcion_Jerarquia()))) &&
            ((this.clientes==null && other.getClientes()==null) || 
             (this.clientes!=null &&
              java.util.Arrays.equals(this.clientes, other.getClientes()))) &&
            ((this.colors==null && other.getColors()==null) || 
             (this.colors!=null &&
              java.util.Arrays.equals(this.colors, other.getColors())));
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
        if (getProductTypeHierarchy() != null) {
            _hashCode += getProductTypeHierarchy().hashCode();
        }
        if (getEventType() != null) {
            _hashCode += getEventType().hashCode();
        }
        if (getItemCatGroup() != null) {
            _hashCode += getItemCatGroup().hashCode();
        }
        if (getStyleCode() != null) {
            _hashCode += getStyleCode().hashCode();
        }
        if (getStyleName() != null) {
            _hashCode += getStyleName().hashCode();
        }
        if (getStyleStatus() != null) {
            _hashCode += getStyleStatus().hashCode();
        }
        if (getProductUOM() != null) {
            _hashCode += getProductUOM().hashCode();
        }
        if (getFit() != null) {
            _hashCode += getFit().hashCode();
        }
        if (getFormOfUse() != null) {
            _hashCode += getFormOfUse().hashCode();
        }
        if (getCollection() != null) {
            _hashCode += getCollection().hashCode();
        }
        if (getFabricType() != null) {
            _hashCode += getFabricType().hashCode();
        }
        if (getTheme() != null) {
            _hashCode += getTheme().hashCode();
        }
        if (getSector() != null) {
            _hashCode += getSector().hashCode();
        }
        if (getCategory() != null) {
            _hashCode += getCategory().hashCode();
        }
        if (getBrandExtention() != null) {
            _hashCode += getBrandExtention().hashCode();
        }
		if (getBrand() != null) {
            _hashCode += getBrand().hashCode();
        }
        if (getBusiness() != null) {
            _hashCode += getBusiness().hashCode();
        }
        if (getUse() != null) {
            _hashCode += getUse().hashCode();
        }
        if (getProductType() != null) {
            _hashCode += getProductType().hashCode();
        }
        if (getProductCycle() != null) {
            _hashCode += getProductCycle().hashCode();
        }
        if (getSourcingType() != null) {
            _hashCode += getSourcingType().hashCode();
        }
        if (getProductSubGroup() != null) {
            _hashCode += getProductSubGroup().hashCode();
        }
        if (getProductCharacteristic() != null) {
            _hashCode += getProductCharacteristic().hashCode();
        }
        if (getColorCycle() != null) {
            _hashCode += getColorCycle().hashCode();
        }
        if (getProductComposition() != null) {
            _hashCode += getProductComposition().hashCode();
        }
        if (getSeasonName() != null) {
            _hashCode += getSeasonName().hashCode();
        }
        if (getActualSizes() != null) {
            _hashCode += getActualSizes().hashCode();
        }
        if (getNandina() != null) {
            _hashCode += getNandina().hashCode();
        }
        if (getCategoria_Prefijada() != null) {
            _hashCode += getCategoria_Prefijada().hashCode();
        }
        if (getSector_sap() != null) {
            _hashCode += getSector_sap().hashCode();
        }
        if (getSistema_origen() != null) {
            _hashCode += getSistema_origen().hashCode();
        }
        if (getIdentificador_sp() != null) {
            _hashCode += getIdentificador_sp().hashCode();
        }
        if (getVendorCustomerRef() != null) {
            _hashCode += getVendorCustomerRef().hashCode();
        }
        if (getNoOfPieces() != null) {
            _hashCode += getNoOfPieces().hashCode();
        }
        if (getIsProductSet() != null) {
            _hashCode += getIsProductSet().hashCode();
        }
        if (getDescription() != null) {
            _hashCode += getDescription().hashCode();
        }
        if (getCareWashInstructions() != null) {
            _hashCode += getCareWashInstructions().hashCode();
        }
        if (getIsSpecial() != null) {
            _hashCode += getIsSpecial().hashCode();
        }
        if (getLeadTime() != null) {
            _hashCode += getLeadTime().hashCode();
        }
        if (getTargetRetailPriceForCostsheet() != null) {
            _hashCode += getTargetRetailPriceForCostsheet().hashCode();
        }
        if (getTargetRetailPrice() != null) {
            _hashCode += getTargetRetailPrice().hashCode();
        }
        if (getTargetCost() != null) {
            _hashCode += getTargetCost().hashCode();
        }
        if (getStyleVolume() != null) {
            _hashCode += getStyleVolume().hashCode();
        }
        if (getVolumeUOM() != null) {
            _hashCode += getVolumeUOM().hashCode();
        }
        if (getActualRetailPrice() != null) {
            _hashCode += getActualRetailPrice().hashCode();
        }
        if (getActualCost() != null) {
            _hashCode += getActualCost().hashCode();
        }
        if (getActualStyleVolume() != null) {
            _hashCode += getActualStyleVolume().hashCode();
        }
        if (getActualVolumeUOM() != null) {
            _hashCode += getActualVolumeUOM().hashCode();
        }
        if (getCountry() != null) {
            _hashCode += getCountry().hashCode();
        }
        if (getSetQuantity() != null) {
            _hashCode += getSetQuantity().hashCode();
        }
        if (getManufacturerPartNumber() != null) {
            _hashCode += getManufacturerPartNumber().hashCode();
        }
        if (getPreviousMaterial() != null) {
            _hashCode += getPreviousMaterial().hashCode();
        }
		if (getKeywords() != null) {
            _hashCode += getKeywords().hashCode();
        }
		if (getDestination() != null) {
            _hashCode += getDestination().hashCode();
        }
		if (getDelicatePackaging() != null) {
            _hashCode += getDelicatePackaging().hashCode();
        }
        if (getDescripcion_Jerarquia() != null) {
            _hashCode += getDescripcion_Jerarquia().hashCode();
        }
        if (getClientes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getClientes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getClientes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getColors() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getColors());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getColors(), i);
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
        new org.apache.axis.description.TypeDesc(PLMProductRow.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:crystal:flexplm:maestros", ">PLMProduct>row"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transactionId");
        elemField.setXmlName(new javax.xml.namespace.QName("", "TransactionId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("productTypeHierarchy");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ProductTypeHierarchy"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("eventType");
        elemField.setXmlName(new javax.xml.namespace.QName("", "EventType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("itemCatGroup");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ItemCatGroup"));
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
        elemField.setFieldName("styleName");
        elemField.setXmlName(new javax.xml.namespace.QName("", "StyleName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("styleStatus");
        elemField.setXmlName(new javax.xml.namespace.QName("", "StyleStatus"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("productUOM");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ProductUOM"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("fit");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Fit"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("formOfUse");
        elemField.setXmlName(new javax.xml.namespace.QName("", "FormOfUse"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("collection");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Collection"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("fabricType");
        elemField.setXmlName(new javax.xml.namespace.QName("", "FabricType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("theme");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Theme"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("sector");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Sector"));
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
        elemField.setFieldName("brandExtention");
        elemField.setXmlName(new javax.xml.namespace.QName("", "BrandExtention"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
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
        elemField.setFieldName("business");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Business"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("use");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Use"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("productType");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ProductType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("productCycle");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ProductCycle"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("sourcingType");
        elemField.setXmlName(new javax.xml.namespace.QName("", "SourcingType"));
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
        elemField.setFieldName("productCharacteristic");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ProductCharacteristic"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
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
        elemField.setFieldName("productComposition");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ProductComposition"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("seasonName");
        elemField.setXmlName(new javax.xml.namespace.QName("", "SeasonName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("actualSizes");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ActualSizes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("nandina");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Nandina"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("categoria_Prefijada");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Categoria_Prefijada"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("sector_sap");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Sector_sap"));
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
        elemField.setFieldName("vendorCustomerRef");
        elemField.setXmlName(new javax.xml.namespace.QName("", "VendorCustomerRef"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("noOfPieces");
        elemField.setXmlName(new javax.xml.namespace.QName("", "NoOfPieces"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("isProductSet");
        elemField.setXmlName(new javax.xml.namespace.QName("", "IsProductSet"));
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
        elemField.setFieldName("careWashInstructions");
        elemField.setXmlName(new javax.xml.namespace.QName("", "CareWashInstructions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("isSpecial");
        elemField.setXmlName(new javax.xml.namespace.QName("", "IsSpecial"));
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
        elemField.setFieldName("targetRetailPriceForCostsheet");
        elemField.setXmlName(new javax.xml.namespace.QName("", "TargetRetailPriceForCostsheet"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("targetRetailPrice");
        elemField.setXmlName(new javax.xml.namespace.QName("", "TargetRetailPrice"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("targetCost");
        elemField.setXmlName(new javax.xml.namespace.QName("", "TargetCost"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("styleVolume");
        elemField.setXmlName(new javax.xml.namespace.QName("", "StyleVolume"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("volumeUOM");
        elemField.setXmlName(new javax.xml.namespace.QName("", "VolumeUOM"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("actualRetailPrice");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ActualRetailPrice"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("actualCost");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ActualCost"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("actualStyleVolume");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ActualStyleVolume"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("actualVolumeUOM");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ActualVolumeUOM"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("country");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Country"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("setQuantity");
        elemField.setXmlName(new javax.xml.namespace.QName("", "setQuantity"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("manufacturerPartNumber");
        elemField.setXmlName(new javax.xml.namespace.QName("", "ManufacturerPartNumber"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
		elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("previousMaterial");
        elemField.setXmlName(new javax.xml.namespace.QName("", "PreviousMaterial"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
		
		elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("keywords");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Keywords"));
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
        elemField.setFieldName("delicatePackaging");
        elemField.setXmlName(new javax.xml.namespace.QName("", "DelicatePackaging"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
		
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("descripcion_Jerarquia");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Descripcion_Jerarquia"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("clientes");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Clientes"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:crystal:flexplm:maestros", ">>PLMProduct>row>Clientes"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("colors");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Colors"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:crystal:flexplm:maestros", ">>PLMProduct>row>Colors"));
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
