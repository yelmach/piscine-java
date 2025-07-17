package ChifoumiAction;

public class Chifoumi {
    public static ChifoumiAction getActionBeatenBy(ChifoumiAction chifoumiAction) {
            switch (chifoumiAction) {
                case ROCK:
                    return SCISSOR;
                case PAPER:
                return ROCK;
            case SCISSOR:
                return PAPER;
        }
    }   
}