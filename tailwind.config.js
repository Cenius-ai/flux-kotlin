/** @type {import('tailwindcss').Config} */
module.exports = {
  content: [
    "./src/main/kotlin/**/*.kt",
  ],
  darkMode: 'class',
  theme: {
    extend: {
      colors: {
        background: '#f7fcf5',
        foreground: '#0e150c',
        card: '#fdfffd',
        'card-foreground': '#0e150c',
        primary: '#399d57',
        'on-primary': '#111111',
        accent: '#399d57',
        'on-accent': '#111111',
        secondary: '#e9efe8',
        'on-secondary': '#0e150c',
        muted: '#e9efe8',
        'muted-foreground': '#5d665b',
        border: '#dbe0d9',
        ring: '#399d57',
        destructive: '#c9302d',
        'on-destructive': '#ffffff',
      },
      fontFamily: {
        heading: ['Urbanist', 'sans-serif'],
        body: ['Mulish', 'sans-serif'],
      },
      borderRadius: {
        xl: '0.75rem',
        '2xl': '1rem',
      },
    },
  },
  plugins: [],
}
