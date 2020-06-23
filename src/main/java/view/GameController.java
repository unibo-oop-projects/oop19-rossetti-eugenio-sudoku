package view;

import java.util.List;

import com.google.common.base.Optional;

import javafx.util.Pair;

public interface GameController extends SceneController {

    /**
     * 
     * @param list
     */
    void viewUpdate(List<Pair<Optional<Integer>, Boolean>> list);

}
