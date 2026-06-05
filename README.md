# Lab 05 – GUI Programming

## Cấu trúc thư mục

```
lab05/
├── answers.txt                          ← Trả lời câu hỏi
├── GUIProject/
│   └── src/hust/soict/dsai/
│       ├── swing/
│       │   ├── AWTAccumulator.java      ← Bài 1.1
│       │   ├── SwingAccumulator.java    ← Bài 1.2
│       │   └── NumberGrid.java          ← Bài 2.2
│       └── javafx/
│           ├── Painter.fxml             ← Bài 4 (layout)
│           ├── PainterController.java   ← Bài 4.2 + 4.4 (Eraser)
│           └── Painter.java             ← Bài 4.3
└── AimsProject/
    └── src/hust/soict/dsai/aims/
        ├── Aims.java                    ← Main entry point
        ├── exception/
        │   ├── PlayerException.java     ← Bài 13
        │   └── LimitExceededException.java
        ├── media/
        │   ├── Media.java               ← Abstract, equals() bài 15
        │   ├── Playable.java            ← Interface, throws PlayerException
        │   ├── Book.java
        │   ├── Track.java               ← play() throws PlayerException
        │   ├── DigitalVideoDisc.java    ← play() throws PlayerException
        │   └── CompactDisc.java         ← play() với try-catch per track
        ├── cart/
        │   └── Cart.java                ← ObservableList, LimitExceededException
        ├── store/
        │   └── Store.java
        └── screen/
            ├── StoreScreen.java         ← Bài 3 – View Store (Swing)
            ├── MediaStore.java          ← Bài 3.4 – ô media trong store
            ├── CartScreen.java          ← Bài 6 – Swing+JFXPanel
            ├── CartScreenController.java← Bài 7,8,9,10
            ├── cart.fxml                ← Bài 5 – View Cart layout
            ├── AddItemToStoreScreen.java← Bài 11 – base class (Inheritance)
            ├── AddBookToStoreScreen.java
            ├── AddCompactDiscToStoreScreen.java
            └── AddDigitalVideoDiscToStoreScreen.java
```

## Yêu cầu

- **JDK 11+** với JavaFX (hoặc JDK 8 có JavaFX built-in)
- Nếu dùng JDK 11+ cần thêm **JavaFX SDK** vào classpath

## Chạy trong Eclipse / IntelliJ

### GUIProject
1. Import project, thêm thư viện JavaFX nếu cần
2. Chạy `AWTAccumulator` hoặc `SwingAccumulator` (main method)
3. Chạy `NumberGrid` (main method)
4. Chạy `Painter` (main method – cần JavaFX)

### AimsProject
1. Import project, thêm thư viện JavaFX vào classpath
2. Thêm VM option: `--add-opens javafx.graphics/com.sun.javafx.application=ALL-UNNAMED`
   (nếu dùng Java module system)
3. Chạy `Aims.java`

## Tính năng đã implement

| Section | Nội dung | Trạng thái |
|---------|----------|------------|
| 1.1 | AWTAccumulator | ✅ |
| 1.2 | SwingAccumulator | ✅ |
| 2.2 | NumberGrid (DEL + C) | ✅ |
| 3 | View Store Screen (Swing) | ✅ |
| 3.2 | Play + Add to cart buttons | ✅ |
| 4 | JavaFX Painter | ✅ |
| 4.4 | Eraser feature | ✅ |
| 5 | cart.fxml (Scene Builder) | ✅ |
| 6 | CartScreen (JFXPanel) | ✅ |
| 7 | TableView + ObservableList | ✅ |
| 8 | ChangeListener + updateButtonBar | ✅ |
| 9 | Remove media | ✅ |
| 10 | FilteredList (bonus) | ✅ |
| 11 | Complete AIMS GUI | ✅ |
| 12 | Exception handling review | ✅ |
| 13 | PlayerException | ✅ |
| 14 | Aims class updated | ✅ |
| 15 | equals() method | ✅ |
