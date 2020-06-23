package view;

import java.util.List;
import com.google.common.base.Optional;
import javafx.util.Pair;
import utilities.Scenes;

public interface View {

    /**
     * 
     */
    void init();

    /**
     * 
     * @param nextScene
     */
    void setScene(Scenes nextScene);

    /**
     * 
     * @param list
     */
    void boardUpdate(List<Pair<Optional<Integer>, Boolean>> list);
}
