package com.citibank.aem.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.*;
import org.apache.sling.models.annotations.injectorspecific.*;

import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;

@Model(
        adaptables = Resource.class,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class RewardsCalculatorModel {

    // ================= BASIC FIELDS =================
    @ValueMapValue
    private String title;

    @ValueMapValue
    private String buttonLabel;

    @ValueMapValue
    private Double freshFunds;

    @ValueMapValue
    private Double investAmount;

    @ValueMapValue
    private Double defaultDeposit;

    @ValueMapValue
    private Double rate6Months;

    @ValueMapValue
    private Double rate3Months;

    @ValueMapValue
    private String textColor;

    // ================= MULTIFIELD =================
    @ChildResource(name = "rewardOptions")
    private Resource rewardOptionsResource;

    private List<Option> rewardOptions = new ArrayList<>();

    @PostConstruct
    protected void init() {

        if (rewardOptionsResource != null) {
            for (Resource child : rewardOptionsResource.getChildren()) {

                Option option = new Option();
                option.setTitle(child.getValueMap().get("title", ""));
                option.setValue(child.getValueMap().get("value", 0));

                rewardOptions.add(option);
            }
        }
    }

    // ================= GETTERS =================

    public String getTitle() {
        return title;
    }

    public String getButtonLabel() {
        return buttonLabel;
    }

    public String getFreshFunds() {
        return String.format("%.0f", freshFunds);
    }
    public String getInvestAmount() {
        return String.format("%.0f", investAmount);
    }

    public String getDefaultDeposit() {
        return  String.format("%.0f", defaultDeposit);
    }

    public Double getRate6Months() {
        return rate6Months;
    }

    public Double getRate3Months() {
        return rate3Months;
    }

    public String getTextColor() {
        return textColor;
    }

    public List<Option> getRewardOptions() {
        return rewardOptions;
    }

    // ================= INNER CLASS =================
    public static class Option {

        private String title;
        private double value;

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public double getValue() {
            return value;
        }

        public void setValue(double value) {
            this.value = value;
        }
    }
}