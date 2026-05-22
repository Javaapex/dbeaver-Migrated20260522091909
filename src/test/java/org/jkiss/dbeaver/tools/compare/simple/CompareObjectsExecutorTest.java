```java
package org.jkiss.dbeaver.tools.compare.simple;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CompareObjectsExecutorTest {

    @Mock
    private CompareObjectsSettings settings;

    @Mock
    private DBRProgressMonitor monitor;

    @Mock
    private List<DBNDatabaseNode> nodes;

    @InjectMocks
    private CompareObjectsExecutor executor;

    @BeforeEach
    public void setup() {
        when(settings.getNodes()).thenReturn(new ArrayList<>());
        when(monitor.isCanceled()).thenReturn(false);
    }

    @Test
    public void testCompareObjects() throws DBException, InterruptedException {
        // Test with valid nodes
        when(nodes.size()).thenReturn(2);
        when(nodes.get(0)).thenReturn(mock(DBNDatabaseNode.class));
        when(nodes.get(1)).thenReturn(mock(DBNDatabaseNode.class));
        executor.compareObjects(monitor, nodes);
        verify(monitor).subTask("Initialize nodes");
        verify(monitor).subTask("Compare " + any(String.class));
        verify(executor).compareNodes(monitor, nodes);
        verify(executor).reportObjectsCompareEnd();

        // Test with only one node
        when(nodes.size()).thenReturn(1);
        when(nodes.get(0)).thenReturn(mock(DBNDatabaseNode.class));
        executor.compareObjects(monitor, nodes);
        verify(monitor).subTask("Initialize nodes");
        verify(monitor).subTask("Compare " + any(String.class));
        verify(executor).compareNodes(monitor, nodes);
        verify(executor).reportObjectsCompareEnd();

        // Test with null nodes
        when(nodes.size()).thenReturn(0);
        assertThrows(DBException.class, () -> executor.compareObjects(monitor, nodes));
    }

    @Test
    public void testCompareNodes() throws DBException, InterruptedException {
        // Test with valid nodes
        when(nodes.size()).thenReturn(2);
        when(nodes.get(0)).thenReturn(mock(DBNDatabaseNode.class));
        when(nodes.get(1)).thenReturn(mock(DBNDatabaseNode.class));
        executor.compareNodes(monitor, nodes);
        verify(monitor).subTask("Initialize nodes");
        verify(monitor).subTask("Compare " + any(String.class));
        verify(executor).reportObjectsCompareBegin(nodes);
        verify(executor).compareProperties(monitor, nodes);
        verify(executor).compareChildren(monitor, nodes);
        verify(executor).reportObjectsCompareEnd();

        // Test with only one node
        when(nodes.size()).thenReturn(1);
        when(nodes.get(0)).thenReturn(mock(DBNDatabaseNode.class));
        executor.compareNodes(monitor, nodes);
        verify(monitor).subTask("Initialize nodes");
        verify(monitor).subTask("Compare " + any(String.class));
        verify(executor).reportObjectsCompareBegin(nodes);
        verify(executor).compareProperties(monitor, nodes);
        verify(executor).reportObjectsCompareEnd();

        // Test with null nodes
        when(nodes.size()).thenReturn(0);
        assertThrows(DBException.class, () -> executor.compareNodes(monitor, nodes));
    }

    @Test
    public void testCompareProperties() throws DBException, InterruptedException {
        // Test with valid nodes
        when(nodes.size()).thenReturn(2);
        when(nodes.get(0)).thenReturn(mock(DBNDatabaseNode.class));
        when(nodes.get(1)).thenReturn(mock(DBNDatabaseNode.class));
        executor.compareProperties(monitor, nodes);
        verify(monitor).subTask("Initialize nodes");
        verify(monitor).subTask("Compare " + any(String.class));
        verify(executor).reportObjectsCompareBegin(nodes);
        verify(executor).reportPropertyCompare(any(ObjectPropertyDescriptor.class));
        verify(executor).reportObjectsCompareEnd();

        // Test with only one node
        when(nodes.size()).thenReturn(1);
        when(nodes.get(0)).thenReturn(mock(DBNDatabaseNode.class));
        executor.compareProperties(monitor, nodes);
        verify(monitor).subTask("Initialize nodes");
        verify(monitor).subTask("Compare " + any(String.class));
        verify(executor).reportObjectsCompareBegin(nodes);
        verify(executor).reportPropertyCompare(any(ObjectPropertyDescriptor.class));
        verify(executor).reportObjectsCompareEnd();

        // Test with null nodes
        when(nodes.size()).thenReturn(0);
        assertThrows(DBException.class, () -> executor.compareProperties(monitor, nodes));
    }

    @Test
    public void testDispose() {
        executor.dispose();
        verify(PropertiesContributor.getInstance()).removeLazyListener(any(ILazyPropertyLoadListener.class));
    }
}
```