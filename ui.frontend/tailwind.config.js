/** @type {import('tailwindcss').Config} */
module.exports = {
  content: [
  "../ui.apps/src/main/content/jcr_root/**/*.html",
  "../ui.apps/src/main/content/jcr_root/**/*.js",
  "../ui.frontend/src/**/*.{js,ts,jsx,tsx}",
  "./src/**/*.{js,ts,jsx,tsx}"
  ],
  safelist: [
    "text-gold",
    "bg-gold",
    "hover:bg-gold-dark",
    "font-citi"
  ],
  theme: {
    extend: {
      colors: {
        gold: "#B4985B",
        goldhover:"#8C6A2F",
        white: "#FFFFFF",
        slate:"#0f172a"
      },
       fontFamily: {
        citi: ["Citi Sans Display", "Roboto", "Helvetica Neue", "sans-serif"],
      }
    }
  },
  plugins: [],
}