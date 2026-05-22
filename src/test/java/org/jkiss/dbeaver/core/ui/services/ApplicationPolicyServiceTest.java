```java
package org.jkiss.dbeaver.core.ui.services;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.eclipse.core.commands.Command;
import org.eclipse.ui.commands.ICommandService;
import org.jkiss.code.NotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class ApplicationPolicyServiceTest {

    @Mock
    private ICommandService commandService;

    @Mock
    private ApplicationPolicyProvider applicationPolicyProvider;

    @InjectMocks
    private ApplicationPolicyService service;

    @BeforeEach
    public void setup() {
        when(applicationPolicyProvider.isPolicyEnabled(any())).thenReturn(false);
    }

    @Test
    public void testDisableStandardProductModification() {
        service.disableStandardProductModification(commandService);
        verify(commandService).getCommand(INSTALL_NEW_SOFTWARE_COMMAND);
        verify(commandService).getCommand(SHOW_MARKETPLACE_COMMAND);
        verify(commandService).getCommand(UPDATE_SOFTWARE_COMMAND);
    }

    @Test
    public void testDisableStandardProductModification_PolicyEnabled() {
        when(applicationPolicyProvider.isPolicyEnabled(POLICY_SOFTWARE_INSTALL_DISABLED)).thenReturn(true);
        service.disableStandardProductModification(commandService);
        verify(commandService).getCommand(INSTALL_NEW_SOFTWARE_COMMAND);
        verify(commandService).getCommand(SHOW_MARKETPLACE_COMMAND);
        verify(commandService).getCommand(UPDATE_SOFTWARE_COMMAND);
    }

    @Test
    public void testDisableStandardProductModification_PolicyEnabledUpdate() {
        when(applicationPolicyProvider.isPolicyEnabled(POLICY_SOFTWARE_UPDATE_DISABLED)).thenReturn(true);
        service.disableStandardProductModification(commandService);
        verify(commandService).getCommand(INSTALL_NEW_SOFTWARE_COMMAND);
        verify(commandService).getCommand(SHOW_MARKETPLACE_COMMAND);
        verify(commandService).getCommand(UPDATE_SOFTWARE_COMMAND);
    }

    @Test
    public void testDisableCommand() {
        Command command = new Command();
        service.disableCommand(commandService, INSTALL_NEW_SOFTWARE_COMMAND);
        verify(commandService).getCommand(INSTALL_NEW_SOFTWARE_COMMAND);
        verify(command).setEnabled(false);
        verify(command).setHandler(null);
    }

    @Test
    public void testDisableCommand_CommandNotFound() {
        service.disableCommand(commandService, INSTALL_NEW_SOFTWARE_COMMAND);
        verify(commandService).getCommand(INSTALL_NEW_SOFTWARE_COMMAND);
    }

    @Test
    public void testIsInstallUpdateDisabled() {
        assertEquals(false, service.isInstallUpdateDisabled());
    }

    @Test
    public void testIsInstallUpdateDisabled_PolicyEnabled() {
        when(applicationPolicyProvider.isPolicyEnabled(POLICY_SOFTWARE_INSTALL_DISABLED)).thenReturn(true);
        assertEquals(true, service.isInstallUpdateDisabled());
    }

    @Test
    public void testIsInstallUpdateDisabled_PolicyEnabledUpdate() {
        when(applicationPolicyProvider.isPolicyEnabled(POLICY_SOFTWARE_UPDATE_DISABLED)).thenReturn(true);
        assertEquals(true, service.isInstallUpdateDisabled());
    }
}
```