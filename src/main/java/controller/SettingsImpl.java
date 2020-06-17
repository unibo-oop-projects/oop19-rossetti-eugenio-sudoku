package controller;

public class SettingsImpl implements Settings {

    private boolean darkTheme;
    private boolean assists;

    public SettingsImpl() {
        this.darkTheme = false;
        this.assists = false;
    }

    @Override
    public boolean isDarkThemeOn() {
        return darkTheme;
    }

    @Override
    public void setDarkTheme(final boolean darkTheme) {
        this.darkTheme = darkTheme;
    }

    @Override
    public boolean isAssistsOn() {
        return assists;
    }

    @Override
    public void setAssists(final boolean assists) {
        this.assists = assists;
    }
}
