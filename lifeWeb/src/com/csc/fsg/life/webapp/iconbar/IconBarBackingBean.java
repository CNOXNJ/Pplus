package com.csc.fsg.life.webapp.iconbar;

// J2EE
import javax.faces.component.html.HtmlCommandButton;

import com.csc.fsg.life.webapp.common.BaseBackingBean;
import com.csc.fsg.life.webapp.common.BaseSessionData;

/* Modifications: ENH863 */

/**
 * This class supports the rendering of the icon bar.
 */
public abstract class IconBarBackingBean
	extends BaseBackingBean
{
	/** Image name suffix for the disabled version of the image. */
    public static final String DISABLED_SUFFIX = "_dis";
	/** Image name suffix for the blinking version of the image. */
    public static final String BLINK_SUFFIX = "_blink";
    /** Image name suffix for the blinking error version of the image. */
    public static final String ERROR_BLINK_SUFFIX = "_errorblink";
    
    public IconBarBackingBean()
    {
    }

    /**
     * Builds the path to the disabled image by appending "_dis" to
     * the current image path.
     * 
     * @param component The component to get the image name from.
     * @return The path to the disabled image.
     */
    public String buildDisabledImage(HtmlCommandButton component)
    {
        String image = component.getImage();
        String extension = image.substring(image.lastIndexOf("."));
        String disabledImage = image.substring(0, image.lastIndexOf("."));
        if (disabledImage.endsWith(DISABLED_SUFFIX))
            return image;
        
        disabledImage += DISABLED_SUFFIX;
        disabledImage += extension;
        
        return disabledImage;
    }

    /**
     * Builds the path to the error blinking image by appending "_errorblink" to
     * the current image path.
     * 
     * @param component The component to get the image name from.
     * @return The path to the blink image.
     */
    public String buildErrorBlinkImage(HtmlCommandButton component)
    {
        String image = component.getImage();
        String extension = image.substring(image.lastIndexOf("."));
        String blinkImage = image.substring(0, image.lastIndexOf("."));
        if (blinkImage.endsWith(ERROR_BLINK_SUFFIX))
            return image;
        
        blinkImage += ERROR_BLINK_SUFFIX;
        blinkImage += extension;
        
        return blinkImage;
    }
    
    /**
     * Builds the path to the blinking image by appending "_blink" to
     * the current image path.
     * 
     * @param component The component to get the image name from.
     * @return The path to the blink image.
     */
    public String buildBlinkImage(HtmlCommandButton component)
    {
        String image = component.getImage();
        String extension = image.substring(image.lastIndexOf("."));
        String blinkImage = image.substring(0, image.lastIndexOf("."));
        if (blinkImage.endsWith(BLINK_SUFFIX))
            return image;
        
        blinkImage += BLINK_SUFFIX;
        blinkImage += extension;
        
        return blinkImage;
    }
    
    /**
     * The default implementation of a method used to determine whether or not
     * the icon bar is to be rendered.
     * 
     * @return boolean
     * 			The flag indicating whether to render the icon bar.
     */
    public boolean isIconBarRendered()
    {
    	return true;
    }
    
    /**
     * Return the display name of the selected environment
     */
    public String getEnvironmentDisplay()
    {
    	BaseSessionData sd = getSessionData();
    	if (sd == null)
    		return "";
    	
    	return sd.getUserContext().getApplicationEnvironment().getDisplayName();
    }
}
