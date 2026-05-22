```java
package org.jkiss.dbeaver.core;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DesktopPreferencesInitializerTest {

    @Mock
    private DBeaverActivator activator;

    @Mock
    private ApplicationPolicyService policyService;

    @Mock
    private RuntimeUtils runtimeUtils;

    @Mock
    private SystemVariablesResolver resolver;

    private DesktopPreferencesInitializer initializer;

    @BeforeEach
    public void setup() {
        initializer = new DesktopPreferencesInitializer();
        when(activator.getBundle()).thenReturn(null);
        when(policyService.isInstallUpdateDisabled()).thenReturn(false);
        when(runtimeUtils.isWindows()).thenReturn(true);
    }

    @Test
    public void testInitializeDefaultPreferences() {
        // Test default values
        DBPPreferenceStore store = new BundlePreferenceStore(null);
        initializer.initializeDefaultPreferences();
        assertEquals(true, store.getBoolean(DBeaverPreferences.AGENT_ENABLED));
        assertEquals(true, store.getBoolean(DBeaverPreferences.LOGS_DEBUG_ENABLED));
        assertEquals(LogOutputStream.DEFAULT_MAX_LOG_SIZE, store.getInt(LogOutputStream.LOGS_MAX_FILE_SIZE));
        assertEquals(LogOutputStream.DEFAULT_MAX_LOG_FILES_COUNT, store.getInt(LogOutputStream.LOGS_MAX_FILES_COUNT));
    }

    @Test
    public void testInitializeDefaultPreferencesResources() {
        // Test resource encoding
        DBPPreferenceStore store = new BundlePreferenceStore(null);
        initializer.initializeDefaultPreferences();
        assertEquals(GeneralUtils.UTF8_ENCODING, store.getString(DBeaverPreferences.DEFAULT_RESOURCE_ENCODING));
    }

    @Test
    public void testInitializeDefaultPreferencesAgent() {
        // Test agent settings
        DBPPreferenceStore store = new BundlePreferenceStore(null);
        initializer.initializeDefaultPreferences();
        assertEquals(true, store.getBoolean(DBeaverPreferences.AGENT_ENABLED));
        assertEquals(true, store.getBoolean(DBeaverPreferences.AGENT_LONG_OPERATION_NOTIFY));
        assertEquals(30, store.getInt(DBeaverPreferences.AGENT_LONG_OPERATION_TIMEOUT));
        assertEquals(true, store.getBoolean(DBeaverPreferences.SECURITY_USE_BOUNCY_CASTLE));
    }

    @Test
    public void testInitializeDefaultPreferencesGeneralUI() {
        // Test general UI settings
        DBPPreferenceStore store = new BundlePreferenceStore(null);
        initializer.initializeDefaultPreferences();
        assertEquals(true, store.getBoolean(DBeaverPreferences.UI_AUTO_UPDATE_CHECK));
        assertEquals(false, store.getBoolean(UIPreferences.UI_USE_EMBEDDED_AUTH));
        assertEquals(true, store.getBoolean(DBeaverPreferences.UI_SHOW_HOLIDAY_DECORATIONS));
        assertEquals(BreadcrumbLocation.IN_STATUS_BAR, store.getInt(DBeaverPreferences.UI_STATUS_BAR_SHOW_BREADCRUMBS));
        assertEquals(true, store.getBoolean(DBeaverPreferences.UI_STATUS_BAR_SHOW_STATUS_LINE));
    }

    @Test
    public void testInitializeDefaultPreferencesQM() {
        // Test QM settings
        DBPPreferenceStore store = new BundlePreferenceStore(null);
        initializer.initializeDefaultPreferences();
        assertEquals(90, store.getInt(QMConstants.PROP_HISTORY_DAYS));
        assertEquals(200, store.getInt(QMConstants.PROP_ENTRIES_PER_PAGE));
        assertEquals(QMObjectType.toString(Arrays.asList(QMObjectType.txn, QMObjectType.query)), store.getString(QMConstants.PROP_OBJECT_TYPES));
        assertEquals(DBCExecutionPurpose.USER + "," + DBCExecutionPurpose.USER_FILTERED + "," + DBCExecutionPurpose.USER_SCRIPT, store.getString(QMConstants.PROP_QUERY_TYPES));
        assertEquals(false, store.getBoolean(QMConstants.PROP_STORE_LOG_FILE));
    }

    @Test
    public void testInitializeDefaultPreferencesLogs() {
        // Test logs settings
        DBPPreferenceStore store = new BundlePreferenceStore(null);
        initializer.initializeDefaultPreferences();
        assertEquals(true, store.getBoolean(DBeaverPreferences.LOGS_DEBUG_ENABLED));
        assertEquals("${" + SystemVariablesResolver.VAR_WORKSPACE + "}" + File.separator + ".metadata" + File.separator + DBConstants.DEBUG_LOG_FILE_NAME, store.getString(DBeaverPreferences.LOGS_DEBUG_LOCATION));
    }

    @Test
    public void testInitializeDefaultPreferencesException() {
        // Test exception handling
        DBPPreferenceStore store = new BundlePreferenceStore(null);
        assertThrows(Exception.class, () -> initializer.initializeDefaultPreferences());
    }
}
```