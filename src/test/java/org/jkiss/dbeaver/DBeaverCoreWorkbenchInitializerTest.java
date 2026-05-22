```java
package org.jkiss.dbeaver;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.eclipse.ui.application.IWorkbenchWindowConfigurer;
import org.jkiss.code.NotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class DBeaverCoreWorkbenchInitializerTest {

    @Mock
    private IWorkbenchWindowConfigurer configurer;

    @Mock
    private DBWorkbench platform;

    @Mock
    private DBWorkbench.Workspace workspace;

    @BeforeEach
    public void setup() {
        when(platform.getWorkspace()).thenReturn(workspace);
    }

    @Test
    public void testInitializeWorkbenchWindow_NoPermission() {
        when(workspace.hasRealmPermission(RMConstants.PERMISSION_CONFIGURATION_MANAGER)).thenReturn(false);
        DBeaverCoreWorkbenchInitializer initializer = new DBeaverCoreWorkbenchInitializer();
        initializer.initializeWorkbenchWindow(configurer);
        verify(configurer).removePreferencePages(PrefPageConnectionsGeneral.PAGE_ID + "/" + PrefPageConnectionTypes.PAGE_ID);
        verify(configurer).removePreferencePages(PrefPageConnectionsGeneral.PAGE_ID + "/" + PrefPageTransactions.PAGE_ID);
    }

    @Test
    public void testInitializeWorkbenchWindow_HasPermission() {
        when(workspace.hasRealmPermission(RMConstants.PERMISSION_CONFIGURATION_MANAGER)).thenReturn(true);
        DBeaverCoreWorkbenchInitializer initializer = new DBeaverCoreWorkbenchInitializer();
        initializer.initializeWorkbenchWindow(configurer);
        verify(configurer, never()).removePreferencePages(anyString());
    }

    @Test
    public void testInitializeWorkbenchWindow_NullConfigurer() {
        DBeaverCoreWorkbenchInitializer initializer = new DBeaverCoreWorkbenchInitializer();
        assertThrows(NullPointerException.class, () -> initializer.initializeWorkbenchWindow(null));
    }

    @Test
    public void testInitializeWorkbenchWindow_NullPlatform() {
        DBeaverCoreWorkbenchInitializer initializer = new DBeaverCoreWorkbenchInitializer();
        when(configurer.getWorkbench()).thenReturn(null);
        assertThrows(NullPointerException.class, () -> initializer.initializeWorkbenchWindow(configurer));
    }
}
```