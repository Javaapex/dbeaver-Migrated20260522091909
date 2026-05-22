```java
package org.jkiss.dbeaver.tools.compare.simple.ui;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.eclipse.jface.wizard.IWizard;
import org.eclipse.ui.IWorkbenchWindow;
import org.jkiss.dbeaver.tools.compare.simple.ui.internal.CompareUIMessages;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CompareWizardDialogTest {

    @Mock
    private IWorkbenchWindow window;

    @Mock
    private IWizard wizard;

    @InjectMocks
    private CompareWizardDialog dialog;

    @BeforeEach
    public void setup() {
        dialog = new CompareWizardDialog(window, wizard);
    }

    @Test
    public void testCreateButtonsForButtonBar() {
        // Test default button text
        dialog.createButtonsForButtonBar(null);
        assertEquals(IDialogConstants.FINISH_ID, dialog.getButton(IDialogConstants.FINISH_ID).getText());

        // Test custom button text
        when(CompareUIMessages.compare_objects_wizard_dialog_button_compare).thenReturn("Custom Text");
        dialog.createButtonsForButtonBar(null);
        assertEquals("Custom Text", dialog.getButton(IDialogConstants.FINISH_ID).getText());
    }

    @Test
    public void testCreateButtonsForButtonBar_NullParent() {
        assertThrows(NullPointerException.class, () -> dialog.createButtonsForButtonBar(null));
    }

    @Test
    public void testCreateButtonsForButtonBar_EmptyParent() {
        Composite parent = new Composite(null);
        dialog.createButtonsForButtonBar(parent);
        assertEquals(0, dialog.getButton(IDialogConstants.FINISH_ID).getParent().getChildren().length);
    }
}
```