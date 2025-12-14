package com.momento.editor;

import java.util.Stack;

//Memento
class EditorState {
    private final String content;
    public EditorState(String content) { this.content = content; }
    public String getContent() { return content; }
}

//Originator
class Editor {
    private String content = "";

    public void type(String words) {
        this.content += words;
    }

    public void edit(int wordPosition, String newWord) {
        String[] words = content.split(" ");

        if (wordPosition >= 0 && wordPosition < words.length) {
            words[wordPosition] = newWord;
            this.content = String.join(" ", words);
        } else {
            System.out.println("Edit failed: Invalid word position " + wordPosition);
        }
    }

    public void delete() {
        this.content = "";
    }

    public String getContent() {
        return content;
    }

    public EditorState save() {
        return new EditorState(this.content);
    }

    public void restore(EditorState state) {
        this.content = state.getContent();
    }
}

//Caretaker
class History {
    private Stack<EditorState> history = new Stack<>();

    public void save(Editor editor) {
        history.push(editor.save());
    }

    public void undo(Editor editor) {
        if (history.size() > 1) {
            history.pop();
            editor.restore(history.peek());
        } else {
            System.out.println("Nothing left to undo.");
        }
    }
}

public class EditorApp {
    public static void main(String[] args) {
        Editor editor = new Editor();
        History history = new History();

        System.out.println("Initial Content: [" + editor.getContent() + "]");
        history.save(editor);

        editor.type("Our Institute is a great Institute");
        history.save(editor);
        System.out.println("Current Content: " + editor.getContent());

        editor.edit(1, "Java Institute");
        history.save(editor);
        System.out.println("Current Content after edit: " + editor.getContent());

        editor.delete();
        history.save(editor);
        System.out.println("Current Content after delete: [" + editor.getContent() + "]");

        System.out.println("\nPerforming Undo Operations..");

        history.undo(editor);
        System.out.println("After first undo (restored from delete): " + editor.getContent());

        history.undo(editor);
        System.out.println("After second undo (restored from edit): " + editor.getContent());

        history.undo(editor);
        System.out.println("After third undo (restored to initial state): [" + editor.getContent() + "]");
    }
}