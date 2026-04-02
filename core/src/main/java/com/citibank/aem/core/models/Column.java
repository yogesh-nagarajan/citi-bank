package com.citibank.aem.core.models;

import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

import java.util.List;

@Model(
    adaptables = org.apache.sling.api.resource.Resource.class,
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class Column {

    @ValueMapValue(name = "title")
    private String title;

    @ChildResource(name = "links")
    private List<ColumnLink> links;

    public String getTitle() {
        return title;
    }

    public List<ColumnLink> getLinks() {
        return links;
    }
}
