package com.citibank.aem.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.*;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(
    adaptables = Resource.class,
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class TeaserModel {

    @ValueMapValue
    private String title;

    @ValueMapValue
    private String description;

    @ValueMapValue
    private String image;

    @ValueMapValue
    private String btn1Text;

    @ValueMapValue
    private String btn1Link;

    @ValueMapValue
    private String btn2Text;

    @ValueMapValue
    private String btn2Link;

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getImage() { return image; }
    public String getBtn1Text() { return btn1Text; }
    public String getBtn1Link() { return btn1Link; }
    public String getBtn2Text() { return btn2Text; }
    public String getBtn2Link() { return btn2Link; }
}