package com.citibank.aem.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

import java.util.List;

@Model(
    adaptables = Resource.class,
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class FooterModel {

    @ValueMapValue(name = "fileReference")
    private String logo;

    @ChildResource(name = "primaryLinks")
    private List<PrimaryLink> primaryLinks;

    @ChildResource(name = "columns")
    private List<Column> columns;

    @ChildResource(name = "secondaryLinks")
    private List<SecondaryLink> secondaryLinks;

    public String getLogo() {
        return logo;
    }

    public List<PrimaryLink> getPrimaryLinks() {
        return primaryLinks;
    }

    public List<Column> getColumns() {
        return columns;
    }

    public List<SecondaryLink> getSecondaryLinks() {
        return secondaryLinks;
    }
}
