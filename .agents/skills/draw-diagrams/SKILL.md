---
name: draw-diagrams
description: >-
  Create clear, editable Excalidraw diagrams for Obsidian notes. Use when an
  explanation needs a visual aid, or a conceptual diagram is needed.
---

# Draw Diagrams

## Goal

Create diagrams that explain one concept clearly and consistently. Prefer
original diagrams over screenshots of source slides.

## Sources

Use the relevant lecture text, PDF, or note section as the source of truth. Do
not copy decorative slide content or add claims not supported by the source.

## Output File

Create an editable drawing beside the target Obsidian note:

- `<Topic>-<Concept>.excalidraw.md` — vault-native editable Excalidraw drawing.

A name example is `LinkedList-Queue-and-Stack.excalidraw.md`.

## Visual Style

Use the **Catppuccin Mocha** palette by default.

### Colors

Use consistent colors for the same meaning throughout a diagram.

- Canvas: `#1e1e2e`.
- Text: `#cdd6f4` or `#bac2de`.
- Muted text: `#a6adc8`.
- Borders and primary accent: `#89b4fa`.
- Secondary accents: `#cba6f7`, `#f9e2af`, `#a6e3a1`, `#74c7ec`, and `#f38ba8`.
- Shapes: `#313244` fills with `#45475a` dividers.

### Typography

- Minimum body text: 16px in Excalidraw.
- Keep labels on or immediately beside their elements, never floating
  disconnected from them.

### General Guidelines

- Leave enough space for arrows and labels.

## Creating the Excalidraw

Create valid Excalidraw JSON with:

- `type: "excalidraw"`
- `version: 2`
- `source: "https://excalidraw.com"`
- a complete `elements` array
- `appState.viewBackgroundColor: "#1e1e2e"`
- `files: {}`

For text labels inside shapes, use separate text elements centered within their
shapes, or a labeled shape. Every shape and text element must have a unique ID.

Prefer a 4:3 composition when the diagram will be embedded in a normal Markdown
page.

## Embedding

Add a heading beneath the matching lecture heading, then embed the vault-native
drawing:

```markdown
#### <Diagram Title>

![[<Topic>-<Concept>.excalidraw.png]]
```

Do not add any other image format or separate image embed.

## Verification

Before reporting completion:

1. Confirm the `.excalidraw.png` file exists and is non-empty.
2. Confirm the drawing data contains the expected elements.
3. Confirm the module note contains exactly one Excalidraw embed.
4. Report the created drawing path.
