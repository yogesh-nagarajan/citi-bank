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
public class RelationshipSectionModel {

    @ValueMapValue
    private String title;

    @ValueMapValue
    private String description;

    @ValueMapValue
    private String tcdescription;

    private List<CardModel> cards = new ArrayList<>();

    private Resource resource;

    public RelationshipSectionModel(Resource resource) {
        this.resource = resource;
    }

    @PostConstruct
    protected void init() {

        for (Resource child : resource.getChildren()) {

            // Skip non-card nodes
            if (!child.getName().startsWith("item")) {
                continue;
            }

            CardModel card = child.adaptTo(CardModel.class);
            if (card != null) {
                cards.add(card);
            }
        }
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getTcdescription() { return tcdescription; }
    public List<CardModel> getCards() { return cards; }
}