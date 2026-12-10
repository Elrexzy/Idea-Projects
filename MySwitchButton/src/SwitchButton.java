public class SwitchButton {
    private ButtonState state;

    public SwitchButton() {
        this.state = new OnState();
        }

    public void press() {
        state = state.next();
        }

     public String currentState() {
        return state.name();
        }

}
