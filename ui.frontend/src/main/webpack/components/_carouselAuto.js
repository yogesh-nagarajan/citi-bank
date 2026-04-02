(function () {

  function initCarousel() {

    const carousels = document.querySelectorAll(".slideCarousel .cmp-carousel__content");

    carousels.forEach(track => {

      const items = track.querySelectorAll(".cmp-carousel__item");

      if (!items.length) {
        return;
      }

      // 🔁 Clone items for infinite loop
      items.forEach(item => {
        const clone = item.cloneNode(true);
        track.appendChild(clone);
      });

      let scrollAmount = 0;

      const gap = 24;
      const step = items[0].offsetWidth + gap;

      const maxScroll = track.scrollWidth / 2; // only original items

      setInterval(() => {

        scrollAmount += step;

        track.scrollTo({
          left: scrollAmount,
          behavior: "smooth"
        });

        // 🔁 Reset silently (no reverse feel)
        if (scrollAmount >= maxScroll) {
          scrollAmount = 0;
          track.scrollTo({
            left: 0,
            behavior: "auto"
          });
        }

      }, 3000);

    });
  }

  if (document.readyState === "loading") {
    document.addEventListener("DOMContentLoaded", initCarousel);
  } else {
    initCarousel();
  }

})();