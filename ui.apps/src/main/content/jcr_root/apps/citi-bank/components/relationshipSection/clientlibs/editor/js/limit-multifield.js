(function (document, $) {
  "use strict";

  $(document).on("dialog-ready", function () {

    $(".limit-multifield").each(function () {
      const multifield = $(this);
      const maxItems = parseInt(multifield.data("max-items"), 10) || 3;

      const coralMultifield = multifield[0];
      const addButton = multifield.find("button[coral-multifield-add]");

      function toggleAddButton() {
        const items = coralMultifield.items.length;

        if (items >= maxItems) {
          addButton.attr("disabled", true);
        } else {
          addButton.removeAttr("disabled");
        }
      }

      // Initial check
      toggleAddButton();

      // Listen for add/remove
      multifield.on("coral-collection:add coral-collection:remove", function () {
        toggleAddButton();
      });

    });

  });

})(document, Granite.$);