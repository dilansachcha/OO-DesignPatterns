package com.composite.dp;

import java.util.ArrayList;
import java.util.List;

// 1. The "Component" Interface
// Declares the common operation(s) for both simple (Leaf) and complex (Composite) objects.
interface DocumentComponent {
    void render(String indent);
}

// 2. The "Leaf" Classes
// Represent the individual objects. They implement the Component interface but have no children.
class Textbox implements DocumentComponent {
    private String text;
    public Textbox(String text) { this.text = text; }
    @Override
    public void render(String indent) {
        System.out.println(indent + "Textbox: \"" + text + "\"");
    }
}

class Image implements DocumentComponent {
    private String imageUrl;
    public Image(String imageUrl) { this.imageUrl = imageUrl; }
    @Override
    public void render(String indent) {
        System.out.println(indent + "Image: [" + imageUrl + "]");
    }
}

class Table implements DocumentComponent {
    @Override
    public void render(String indent) {
        System.out.println(indent + "Table: [Table with rows and columns]");
    }
}

// 3. The "Composite" Class
// Represents a group object that can contain both leaves and other composites.
class Section implements DocumentComponent {
    private String title;
    // The core of the pattern: a list that holds any type of DocumentComponent.
    private List<DocumentComponent> children = new ArrayList<>();

    public Section(String title) { this.title = title; }

    public void add(DocumentComponent component) {
        children.add(component);
    }

    // The Composite's operation is recursive. It delegates the operation to its children.
    @Override
    public void render(String indent) {
        System.out.println(indent + "Section: " + title);
        for (DocumentComponent component : children) {
            component.render(indent + "  ");
        }
    }
}

// Another Composite class, can also hold any DocumentComponent.
class Page implements DocumentComponent {
    private String pageNumber;
    private List<DocumentComponent> children = new ArrayList<>();

    public Page(String pageNumber) { this.pageNumber = pageNumber; }

    public void add(DocumentComponent component) {
        children.add(component);
    }

    @Override
    public void render(String indent) {
        System.out.println(indent + "Page: " + pageNumber);
        for (DocumentComponent component : children) {
            component.render(indent + "  ");
        }
    }
}

// 4. The "Client"
// The client code builds the tree and interacts with it via the common Component interface.
public class DocumentEditor {
    public static void main(String[] args) {
        // Create individual leaf components
        DocumentComponent textbox1 = new Textbox("Hello Composite Pattern!");
        DocumentComponent image1 = new Image("logo.png");

        // Create a composite component (Section) and add leaves to it
        Section introductionSection = new Section("Introduction");
        introductionSection.add(textbox1);

        // Create another composite and add a leaf to it
        Section mainContentSection = new Section("Main Content");
        mainContentSection.add(image1);

        // Create a nested structure: add a Section inside another Section
        Section subSection = new Section("Subsection");
        subSection.add(new Textbox("This is a subsection."));
        mainContentSection.add(subSection);

        // Create the top-level composite (Page) and add the sections to it
        Page page1 = new Page("Page 1");
        page1.add(introductionSection);
        page1.add(mainContentSection);

        // Render the entire document with a single call on the top-level object.
        System.out.println("--- Rendering Document ---");
        page1.render("");
    }
}
