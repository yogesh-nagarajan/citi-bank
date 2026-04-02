package com.citibank.aem.core.models;

import java.util.Calendar;
import java.util.List;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(
    adaptables = Resource.class,
    resourceType = "citi-bank/components/footerLinks",
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class FooterLinksModel {

    @ValueMapValue
    private String appTitle;

    @ValueMapValue
    private String googlePlayImage;

    @ValueMapValue
    private String appStoreImage;

    @ValueMapValue
    private String googlePlayLink;

    @ValueMapValue
    private String appStoreLink;

    @ValueMapValue
    private String sdicIcon;


    @ChildResource(name = "socialLinks")
    private List<SocialItemModel> socialLinks;

    @ValueMapValue
    private String legalText;

    public String getAppTitle() {
        return appTitle;
    }

    public String getGooglePlayImage() {
    return googlePlayImage;
}

    public String getAppStoreImage() {
    return appStoreImage;
}

    public String getGooglePlayLink() {
        return googlePlayLink;
    }

    public String getAppStoreLink() {
        return appStoreLink;
    }
    public String getSdicIcon() {
    return sdicIcon;
    }

    public List<SocialItemModel> getSocialLinks() {
        return socialLinks;
    }

    public String getLegalText() {
        if (legalText==null) {
            return "";
        }
        int year = Calendar.getInstance().get(Calendar.YEAR);
        return legalText.replace("{year}", String.valueOf(year));
    }

}
