package com.citibank.aem.core.models;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(
    adaptables = Resource.class,
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class HeaderComponentModel {

    @ValueMapValue
    private String logo;

    @ValueMapValue
    private String signOnImage;

    @ValueMapValue
    private String mainLink;

    @ValueMapValue
    private String signOnLinks;

    @ValueMapValue
    private String primaryText;

     @ValueMapValue
    private String primaryLink;

     @ValueMapValue
    private String secondaryText;

     @ValueMapValue
    private String secondaryLink;


    // --- GETTERS ---

    public String getSignOnLinks() {
        return signOnLinks;
    }


     public String getPrimaryText() {
         return primaryText;
     }


     public String getPrimaryLink() {
         return primaryLink;
     }


     public String getSecondaryText() {
         return secondaryText;
     }


     public String getSecondaryLink() {
         return secondaryLink;
     }


    public String getLogo() {
        return logo;
    }


    public String getSignOnImage() {
        return signOnImage;
    }

    public String getMainLink() {
        return mainLink;
    }
}