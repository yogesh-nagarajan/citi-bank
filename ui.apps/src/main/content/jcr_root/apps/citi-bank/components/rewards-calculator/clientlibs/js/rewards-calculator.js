(function () {
    console.log("Rewards Calculator Initialized");

    const getEl = (id) => document.getElementById(id);

    function calculate() {
        const cgfreshfunds = getEl("cgfreshfunds");
        const cginvest = getEl("cginvest");
        const cgdpamnt = getEl("cgdpamnt");
        const cgmonths = getEl("cgmonths");
        
        const cgtotrewards = getEl("cgtotrewards");
        const cgtdrates = getEl("cgtdrates");
        const cgtottd = getEl("cgtottd");
        const cgtottrw = getEl("cgtottrw");

        if (!cgfreshfunds || !cginvest || !cgdpamnt || !cgmonths) return;

        const freshFunds = parseInt(cgfreshfunds.value.replace(/,/g, "")) || 0;
        const investmentAmount = parseInt(cginvest.value.replace(/,/g, "")) || 0;
        const depositAmount = parseInt(cgdpamnt.value.replace(/,/g, "")) || 0;

        let baseReward = 0;
        if (freshFunds >= 350000 && freshFunds <= 1499999) {
            baseReward = 888;
        } else if (freshFunds >= 1500000 && freshFunds <= 4499999) {
            baseReward = 5388;
        } else if (freshFunds >= 4500000 && freshFunds <= 6999999) {
            baseReward = 17988;
        } else if (freshFunds >= 7000000) {
            baseReward = 31888;
        }

        const investmentBonus = 1000 * Math.floor(investmentAmount / 100000);

        let checkboxRewards = 0;
        document.querySelectorAll('input[name="cgrewardsamt"]:checked').forEach(el => {
            checkboxRewards += parseInt(el.value, 10) || 0;
        });

        const welcomerewards = baseReward + investmentBonus + checkboxRewards;
        if (cgtotrewards) cgtotrewards.textContent = welcomerewards.toLocaleString();

        const tenureMonths = parseInt(cgmonths.value, 10) || 3;
        let tdrate = 0;

        if (tenureMonths == 3) {
            if (depositAmount < 1500000) {  
                tdrate = 0.013;
                if (cgtdrates) cgtdrates.value = "1.30% p.a.";
            } else {
                tdrate = 0.0155;
                if (cgtdrates) cgtdrates.value = "1.50% p.a.";
            }
        } else if (tenureMonths == 6) {
            if (depositAmount < 1500000) {
                tdrate = 0.012;
                if (cgtdrates) cgtdrates.value = "1.20% p.a.";
            } else {
                tdrate = 0.014;
                if (cgtdrates) cgtdrates.value = "1.40% p.a.";
            }
        } else {
            tdrate = 0;
            if (cgtdrates) cgtdrates.value = "N/A";
        }

        const interestAmount = ((depositAmount * tdrate) / 12) * tenureMonths;
        if (cgtottd) cgtottd.textContent = Math.round(interestAmount).toLocaleString('en-SG');
        
        const totalRewards = welcomerewards + interestAmount;
        if (cgtottrw) cgtottrw.textContent = Math.round(totalRewards).toLocaleString('en-SG');
    }

    // Use event delegation for checkboxes and individual listeners for other inputs
    document.addEventListener("input", (e) => {
        if (e.target.id === "cgfreshfunds" || e.target.id === "cginvest" || e.target.id === "cgdpamnt" || e.target.id === "cgmonths") {
            calculate();
        }
    });

    document.addEventListener("change", (e) => {
        if (e.target.name === "cgrewardsamt" || e.target.id === "cgmonths") {
            calculate();
        }
    });

    // Run once on load
    if (document.readyState === "loading") {
        document.addEventListener("DOMContentLoaded", calculate);
    } else {
        calculate();
    }
})();