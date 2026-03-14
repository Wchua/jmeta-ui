package io.jmeta.ui.theme.css;

public final class AvatarCss {
    public static final String CSS = """
            /* ── Avatar ── */
            .jm-avatar {
              display: inline-flex; align-items: center; justify-content: center;
              border-radius: 50%; overflow: hidden; flex-shrink: 0;
              background: var(--jm-primary-100); color: var(--jm-primary-700);
              font-weight: 600; font-size: 0.875rem; line-height: 1;
            }
            .jm-avatar img { width: 100%; height: 100%; object-fit: cover; }
            .jm-avatar--xs  { width: 1.5rem;  height: 1.5rem;  font-size: 0.625rem; }
            .jm-avatar--sm  { width: 2rem;    height: 2rem;    font-size: 0.75rem; }
            .jm-avatar--md  { width: 2.5rem;  height: 2.5rem;  font-size: 0.875rem; }
            .jm-avatar--lg  { width: 3.5rem;  height: 3.5rem;  font-size: 1.25rem; }
            .jm-avatar--xl  { width: 5rem;    height: 5rem;    font-size: 1.75rem; }
            .jm-avatar--square { border-radius: var(--jm-radius-md); }
            .jm-avatar-group { display: flex; }
            .jm-avatar-group .jm-avatar {
              border: 2px solid var(--jm-bg-raised); margin-left: -0.75rem;
            }
            .jm-avatar-group .jm-avatar:first-child { margin-left: 0; }
            """;
}
