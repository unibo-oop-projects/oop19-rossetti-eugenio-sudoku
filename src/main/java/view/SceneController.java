package view;

import controller.SudokuGameHandler;

public interface SceneController {

    void setSudokuGameHandler(SudokuGameHandler handler);

    void setView(View view);

    void setSettings();

}
