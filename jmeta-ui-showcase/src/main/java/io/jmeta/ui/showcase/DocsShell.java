package io.jmeta.ui.showcase;

import io.jmeta.ui.engine.JMetaTemplate;
import io.jmeta.ui.engine.RenderContext;
import io.jmeta.ui.theme.Theme;

import java.util.List;

/**
 * The outer docs layout: sticky sidebar + main content area.
 * Uses the "content" slot for the page body.
 */
public final class DocsShell implements JMetaTemplate<DocsShell.Props> {

    public record NavItem(String href, String label) {
    }

    public record NavGroup(String title, List<NavItem> items) {
    }

    public record Props(
            String pageTitle,
            List<NavGroup> groups,
            Theme theme
    ) {
    }

    @Override
    public void render(Props props, RenderContext ctx) {
        ctx.html("<!DOCTYPE html>")
                .html("<html lang=\"en\">")
                .html("<head>")
                .html("<meta charset=\"UTF-8\">")
                .html("<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">")
                .html("<title>").text(props.pageTitle()).html(" — JMeta UI</title>")
                .html("<link rel=\"preconnect\" href=\"https://fonts.googleapis.com\">")
                .html("<link href=\"https://fonts.googleapis.com/css2?family=DM+Sans:ital,opsz,wght@0,9..40,300;0,9..40,400;0,9..40,500;0,9..40,600;1,9..40,400&family=DM+Mono:wght@400;500&family=DM+Serif+Display&display=swap\" rel=\"stylesheet\">")
                .html("<style>")
                .html(props.theme().css())
                .html(showcaseCss())
                .html("</style>")
                .html("</head>")
                .html("<body>");

        ctx.html("<div class=\"sc-layout\">");

        // ── Sidebar ──────────────────────────────────────────────────────────
        ctx.html("<nav class=\"sc-nav\" id=\"sc-nav\">");
        ctx.html("<div class=\"sc-nav__header\">")
                .html("<div class=\"sc-nav__logo\">JMeta <em>UI</em></div>")
                .html("<span class=\"sc-nav__version\">v1.0</span>")
                .html("</div>");

        for (var group : props.groups()) {
            ctx.html("<div class=\"sc-nav__group\">")
                    .html("<div class=\"sc-nav__group-label\">").text(group.title()).html("</div>");
            for (var item : group.items()) {
                ctx.html("<a")
                        .attrs()
                        .cls("sc-nav__link")
                        .attr("href", item.href())
                        .end()
                        .html(">").text(item.label()).html("</a>");
            }
            ctx.html("</div>");
        }
        ctx.html("</nav>");

        // ── Main ─────────────────────────────────────────────────────────────
        ctx.html("<div class=\"sc-main\">");
        ctx.slot("content");
        ctx.html("</div>"); // sc-main

        ctx.html("</div>"); // sc-layout

        // Dark mode toggle
        ctx.html("<div class=\"sc-theme-toggle\">")
                .html("<button onclick=\"toggleDark(this)\">🌙 Dark</button>")
                .html("</div>");

        ctx.html("<script>").html(pageJs()).html("</script>");
        ctx.html("</body></html>");
    }

    private static String showcaseCss() {
        return """
                /* ── Layout ── */
                .sc-layout { display:flex; min-height:100vh; }
                
                /* ── Sidebar ── */
                .sc-nav {
                  width:15.5rem; flex-shrink:0; position:sticky; top:0; height:100vh;
                  overflow-y:auto; background:var(--jm-bg-raised);
                  border-right:1px solid var(--jm-border);
                  padding:1.5rem 1rem 3rem;
                  scrollbar-width:thin;
                }
                .sc-nav__header { margin-bottom:1.75rem; padding-left:.25rem; }
                .sc-nav__logo {
                  font-family:var(--jm-font-display); font-size:1.4rem;
                  color:var(--jm-text); line-height:1;
                }
                .sc-nav__logo em { font-style:italic; color:var(--jm-primary-500); }
                .sc-nav__version {
                  display:inline-block; margin-top:.3rem;
                  font-size:.625rem; font-weight:700; text-transform:uppercase;
                  letter-spacing:.08em; background:var(--jm-primary-500); color:white;
                  padding:.15rem .45rem; border-radius:var(--jm-radius-full);
                }
                .sc-nav__group { margin-bottom:1.25rem; }
                .sc-nav__group-label {
                  font-size:.625rem; font-weight:700; text-transform:uppercase;
                  letter-spacing:.1em; color:var(--jm-text-subtle);
                  padding:.25rem .5rem; margin-bottom:.3rem;
                }
                .sc-nav__link {
                  display:block; padding:.375rem .625rem;
                  border-radius:var(--jm-radius); font-size:.875rem; font-weight:500;
                  color:var(--jm-text-muted); text-decoration:none;
                  transition:all var(--jm-duration-fast) var(--jm-ease);
                }
                .sc-nav__link:hover { background:var(--jm-bg-sunken); color:var(--jm-text); }
                .sc-nav__link.active { background:var(--jm-primary-50); color:var(--jm-primary-700); }
                
                /* ── Main ── */
                .sc-main { flex:1; min-width:0; overflow-x:hidden; }
                
                /* ── Hero ── */
                .sc-hero {
                  padding:4.5rem 3rem 3rem;
                  background:linear-gradient(135deg,hsl(221,80%,98%) 0%,hsl(262,70%,98%) 100%);
                  border-bottom:1px solid var(--jm-border); position:relative; overflow:hidden;
                }
                .sc-hero::before {
                  content:''; position:absolute; inset:0; pointer-events:none;
                  background:
                    radial-gradient(ellipse at 15% 60%, hsl(221,80%,91%,.6) 0,transparent 55%),
                    radial-gradient(ellipse at 85% 20%, hsl(262,70%,92%,.5) 0,transparent 45%);
                }
                .sc-hero__inner { position:relative; max-width:52rem; }
                .sc-hero__eyebrow {
                  font-size:.75rem; font-weight:700; text-transform:uppercase;
                  letter-spacing:.12em; color:var(--jm-primary-500); margin-bottom:.75rem;
                }
                .sc-hero__title {
                  font-family:var(--jm-font-display); font-size:clamp(2.25rem,5vw,3.75rem);
                  color:var(--jm-text); line-height:1.05; margin-bottom:1.1rem;
                }
                .sc-hero__title em { font-style:italic; color:var(--jm-primary-500); }
                .sc-hero__desc {
                  font-size:1.0625rem; color:var(--jm-text-muted); max-width:38rem;
                  margin-bottom:2rem; line-height:1.7;
                }
                .sc-hero__chips { display:flex; flex-wrap:wrap; gap:.5rem; margin-bottom:2.5rem; }
                .sc-hero__stats { display:flex; gap:2.5rem; flex-wrap:wrap; }
                .sc-hero__stat-value {
                  font-family:var(--jm-font-display); font-size:2rem;
                  font-weight:700; color:var(--jm-text); line-height:1;
                }
                .sc-hero__stat-label { font-size:.8125rem; color:var(--jm-text-muted); margin-top:.2rem; }
                
                /* ── Content ── */
                .sc-content { padding:3rem; max-width:58rem; }
                
                /* ── Section ── */
                .sc-section { margin-bottom:5rem; scroll-margin-top:1.5rem; }
                @keyframes sc-fade-up { from{opacity:0;transform:translateY(14px)} to{opacity:1;transform:translateY(0)} }
                .sc-section { animation:sc-fade-up .4s var(--jm-ease) both; }
                
                .sc-section__header { margin-bottom:1.75rem; }
                .sc-section__title {
                  font-size:1.375rem; font-weight:700; color:var(--jm-text);
                  display:flex; align-items:center; gap:1rem; margin-bottom:.4rem;
                }
                .sc-section__title::after {
                  content:''; flex:1; height:1px; background:var(--jm-border);
                }
                .sc-section__desc {
                  font-size:.9375rem; color:var(--jm-text-muted); max-width:42rem; line-height:1.7;
                }
                .sc-section__desc code {
                  font-family:var(--jm-font-mono); font-size:.875em;
                  background:var(--jm-bg-sunken); padding:.1em .35em;
                  border-radius:var(--jm-radius-sm); border:1px solid var(--jm-border);
                  color:var(--jm-primary-700);
                }
                
                /* ── Demo block ── */
                .sc-demo {
                  background:var(--jm-bg-raised); border:1px solid var(--jm-border);
                  border-radius:var(--jm-radius-md); overflow:hidden; margin-bottom:1rem;
                }
                .sc-demo__label {
                  font-size:.6875rem; font-weight:700; text-transform:uppercase;
                  letter-spacing:.08em; color:var(--jm-text-subtle);
                  padding:.625rem 1rem; border-bottom:1px solid var(--jm-border);
                  background:var(--jm-bg-sunken);
                  display:flex; align-items:center; justify-content:space-between;
                }
                .sc-demo__code-tag {
                  font-family:var(--jm-font-mono); font-size:.75rem;
                  color:var(--jm-primary-600); font-weight:normal; text-transform:none;
                  letter-spacing:0;
                }
                .sc-demo__body {
                  padding:1.5rem;
                  display:flex; flex-wrap:wrap; align-items:flex-start; gap:.75rem;
                }
                .sc-demo__body--col { flex-direction:column; align-items:stretch; }
                .sc-demo__body--center { justify-content:center; }
                .sc-demo__body--vcenter { align-items:center; }
                
                .sc-grid {
                  display:grid; gap:1rem;
                  grid-template-columns:repeat(auto-fill,minmax(280px,1fr));
                }
                .sc-grid--2 { grid-template-columns:repeat(auto-fill,minmax(360px,1fr)); }
                .sc-grid--3 { grid-template-columns:repeat(3,1fr); }
                .sc-grid--4 { grid-template-columns:repeat(auto-fill,minmax(200px,1fr)); }
                
                /* ── Code snippet ── */
                .sc-code {
                  background:hsl(224,22%,10%); color:hsl(210,20%,82%);
                  border-radius:var(--jm-radius-md); padding:1.25rem 1.5rem;
                  font-family:var(--jm-font-mono); font-size:.8125rem; line-height:1.7;
                  overflow-x:auto; margin-top:.75rem;
                  border:1px solid hsl(224,14%,20%);
                }
                .sc-code .kw  { color:hsl(221,80%,72%); }
                .sc-code .cls { color:hsl(262,65%,75%); }
                .sc-code .str { color:hsl(142,55%,65%); }
                .sc-code .cmt { color:hsl(220,10%,50%); }
                .sc-code .met { color:hsl(38,80%,70%); }
                
                /* ── Theme toggle ── */
                .sc-theme-toggle { position:fixed; bottom:1.5rem; right:1.5rem; z-index:200; }
                .sc-theme-toggle button {
                  background:var(--jm-text); color:var(--jm-bg);
                  border:none; border-radius:var(--jm-radius-full);
                  padding:.55rem 1rem; font-size:.8125rem; font-weight:600;
                  cursor:pointer; box-shadow:var(--jm-shadow-md);
                  font-family:var(--jm-font-sans);
                  transition:all var(--jm-duration) var(--jm-ease);
                }
                .sc-theme-toggle button:hover { transform:translateY(-2px); box-shadow:var(--jm-shadow-lg); }
                
                /* ── Misc ── */
                .gap-sm { gap:.5rem !important; }
                .flex-center { display:flex; align-items:center; gap:.75rem; }
                @media(max-width:768px){
                  .sc-nav { display:none; }
                  .sc-content { padding:1.5rem; }
                  .sc-hero { padding:2rem 1.5rem; }
                  .sc-grid--3 { grid-template-columns:1fr; }
                }
                """;
    }

    private static String pageJs() {
        return """
                // Dark mode toggle
                function toggleDark(btn) {
                  document.body.classList.toggle('dark');
                  btn.textContent = document.body.classList.contains('dark') ? '☀ Light' : '🌙 Dark';
                }
                // Active nav link on scroll
                const sections = document.querySelectorAll('.sc-section[id]');
                const links    = document.querySelectorAll('.sc-nav__link');
                const obs = new IntersectionObserver(entries => {
                  entries.forEach(e => {
                    if (e.isIntersecting) {
                      const id = e.target.id;
                      links.forEach(l => l.classList.toggle('active', l.getAttribute('href') === '#' + id));
                    }
                  });
                }, { rootMargin:'-15% 0px -70% 0px' });
                sections.forEach(s => obs.observe(s));
                // Modal open/close
                document.addEventListener('click', e => {
                  if (e.target.matches('[data-modal-open]'))
                    document.getElementById(e.target.dataset.modalOpen).style.display='flex';
                  if (e.target.matches('[data-modal-close]') || e.target.matches('.jm-modal-backdrop'))
                    e.target.closest('.jm-modal-backdrop').style.display='none';
                  if (e.target.matches('.jm-modal__close'))
                    e.target.closest('.jm-modal-backdrop').style.display='none';
                });
                // Accordion toggle
                document.addEventListener('click', e => {
                  const trigger = e.target.closest('.jm-accordion__trigger');
                  if (trigger) trigger.closest('.jm-accordion__item').classList.toggle('jm-accordion__item--open');
                });
                """;
    }
}