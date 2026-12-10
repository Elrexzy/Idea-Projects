public abstract class ButtonState {
    public abstract ButtonState next();
    public abstract String name();
}

class OnState extends ButtonState {
    @Override
    public ButtonState next() {
        return new AutoOnState();
    }

    @Override
    public String name() {
        return "ON";
    }
}

class AutoOnState extends ButtonState {
    @Override
    public ButtonState next() {
        return new OffState();
    }

    @Override
    public String name() {
        return "AUTO ON";
    }
}

class OffState extends ButtonState {
    @Override
    public ButtonState next() {
        return new AutoOffState();
    }

    @Override
    public String name() {
        return "OFF";
    }
}

class AutoOffState extends ButtonState {
    @Override
    public ButtonState next() {
        return new OnState();
    }

    @Override
    public String name() {
        return "AUTO OFF";
    }
}
