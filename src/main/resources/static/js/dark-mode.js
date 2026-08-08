// Dark mode toggle with localStorage persistence
(function() {
  var html = document.documentElement;
  var toggle = document.getElementById('theme-toggle');

  window.toggleTheme = function() {
    if (html.classList.contains('dark')) {
      html.classList.remove('dark');
      localStorage.setItem('flux-theme', 'light');
    } else {
      html.classList.add('dark');
      localStorage.setItem('flux-theme', 'dark');
    }
  };
})();
