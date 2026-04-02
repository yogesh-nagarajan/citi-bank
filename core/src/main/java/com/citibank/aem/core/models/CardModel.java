package com.citibank.aem.core.models;

import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.apache.sling.api.resource.Resource;

@Model(
    adaptables = Resource.class,
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class CardModel {

    @ValueMapValue
    private String cardTitle;

    @ValueMapValue
    private String cardDescription;

    @ValueMapValue
    private String cardLinkText;

    @ValueMapValue
    private String cardLink;

    public String getCardTitle() { return cardTitle; }
    public String getCardDescription() { return cardDescription; }
    public String getCardLinkText() { return cardLinkText; }
    public String getCardLink() { return cardLink; }
}
