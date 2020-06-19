package controller;

import utilities.Theme;

/**
 * 
 * Interface for SettingsImpl.
 *
 */
public interface Settings {

    /**
     * Check if darkTheme is on.
     * @return if Dark theme is On
     */
    boolean isDarkThemeOn();

    /**
     * Set the darkTheme.
     */
    void setDarkTheme();

    /**
     * Check if assists are enabled.
     * @return if assists are On
     */
    boolean isAssistsOn();

    /**
     * Enabled the assists.
     */
    void setAssists();
    
    Theme getTheme();
}
