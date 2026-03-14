package io.jmeta.ui.theme.css;

public final class InputCss {
    public static final String CSS = """
            /* ── Input / Form ── */
            .jm-field { display: flex; flex-direction: column; gap: var(--jm-space-1); }
            .jm-label {
              font-size: 0.8125rem; font-weight: 500; color: var(--jm-text);
            }
            .jm-label--required::after { content: ' *'; color: var(--jm-danger-text); }
            .jm-hint { font-size: 0.8125rem; color: var(--jm-text-muted); }
            .jm-error { font-size: 0.8125rem; color: var(--jm-danger-text); display: flex; align-items: center; gap: 0.3rem; }
            
            .jm-input-wrap { position: relative; display: flex; align-items: center; }
            .jm-input-wrap .jm-input-icon {
              position: absolute; left: var(--jm-space-3); color: var(--jm-text-subtle);
              pointer-events: none; line-height: 1;
            }
            .jm-input-wrap .jm-input-icon--right { left: auto; right: var(--jm-space-3); }
            
            .jm-input, .jm-textarea, .jm-select {
              width: 100%; padding: 0.5625rem var(--jm-space-3);
              font-family: var(--jm-font-sans); font-size: 0.9375rem; color: var(--jm-text);
              background: var(--jm-bg-raised); border: 1.5px solid var(--jm-border-strong);
              border-radius: var(--jm-radius); outline: none;
              transition: border-color var(--jm-duration) var(--jm-ease),
                          box-shadow var(--jm-duration) var(--jm-ease);
            }
            .jm-input::placeholder, .jm-textarea::placeholder { color: var(--jm-text-subtle); }
            .jm-input:hover, .jm-textarea:hover, .jm-select:hover { border-color: var(--jm-primary-300); }
            .jm-input:focus, .jm-textarea:focus, .jm-select:focus {
              border-color: var(--jm-primary-500);
              box-shadow: 0 0 0 3px hsl(var(--jm-primary-hue), 72%, 50%, 0.15);
            }
            .jm-input--error, .jm-textarea--error { border-color: var(--jm-danger-text) !important; }
            .jm-input--error:focus, .jm-textarea--error:focus {
              box-shadow: 0 0 0 3px rgba(220,38,38,0.12) !important;
            }
            .jm-input--icon-left  { padding-left: 2.5rem; }
            .jm-input--icon-right { padding-right: 2.5rem; }
            .jm-textarea { resize: vertical; min-height: 6rem; }
            .jm-select { cursor: pointer; appearance: none;
              background-image: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 20 20' fill='%236b7280'%3E%3Cpath fill-rule='evenodd' d='M5.23 7.21a.75.75 0 011.06.02L10 11.168l3.71-3.938a.75.75 0 111.08 1.04l-4.25 4.5a.75.75 0 01-1.08 0l-4.25-4.5a.75.75 0 01.02-1.06z'/%3E%3C/svg%3E");
              background-repeat: no-repeat; background-position: right 0.75rem center; background-size: 1.25rem;
              padding-right: 2.5rem;
            }
            
            .jm-checkbox-wrap, .jm-radio-wrap {
              display: flex; align-items: center; gap: var(--jm-space-2); cursor: pointer;
            }
            .jm-checkbox, .jm-radio {
              width: 1rem; height: 1rem; border: 1.5px solid var(--jm-border-strong);
              background: var(--jm-bg-raised); cursor: pointer;
              appearance: none; -webkit-appearance: none; position: relative;
              transition: all var(--jm-duration) var(--jm-ease); flex-shrink: 0;
            }
            .jm-checkbox { border-radius: var(--jm-radius-sm); }
            .jm-radio { border-radius: 50%; }
            .jm-checkbox:checked, .jm-radio:checked {
              background: var(--jm-primary-500); border-color: var(--jm-primary-500);
            }
            .jm-checkbox:checked::after {
              content: ''; position: absolute; left: 50%; top: 50%;
              transform: translate(-50%, -58%) rotate(45deg);
              width: 0.3rem; height: 0.5rem;
              border: 2px solid white; border-top: none; border-left: none;
            }
            .jm-radio:checked::after {
              content: ''; position: absolute; left: 50%; top: 50%;
              transform: translate(-50%, -50%);
              width: 0.4rem; height: 0.4rem; border-radius: 50%; background: white;
            }
            
            .jm-switch-wrap { display: flex; align-items: center; gap: var(--jm-space-2); cursor: pointer; }
            .jm-switch {
              position: relative; width: 2.25rem; height: 1.25rem;
              background: var(--jm-border-strong); border-radius: var(--jm-radius-full);
              transition: background var(--jm-duration) var(--jm-ease);
              cursor: pointer;
            }
            .jm-switch::after {
              content: ''; position: absolute; left: 2px; top: 2px;
              width: calc(1.25rem - 4px); height: calc(1.25rem - 4px);
              border-radius: 50%; background: white;
              box-shadow: 0 1px 3px rgba(0,0,0,0.2);
              transition: transform var(--jm-duration) var(--jm-ease-spring);
            }
            .jm-switch--on { background: var(--jm-primary-500); }
            .jm-switch--on::after { transform: translateX(1rem); }
            """;
}
