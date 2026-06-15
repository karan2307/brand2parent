import { useMemo } from 'react';
import { useNavigate } from 'react-router-dom';
import {
  ReactFlow,
  Background,
  Controls,
  MarkerType,
  type Node,
  type Edge,
} from '@xyflow/react';
import '@xyflow/react/dist/style.css';
import { Box, Card, CardContent, Typography } from '@mui/material';
import type { OwnershipGraph as GraphData } from '@/types';

const nodeColors: Record<string, string> = {
  brand: '#1565c0',
  company: '#2e7d32',
  'wrong-company': '#d32f2f',
};

export default function OwnershipGraph({ graph }: { graph: GraphData }) {
  const navigate = useNavigate();

  const { nodes, edges } = useMemo(() => {
    const flowNodes: Node[] = graph.nodes.map((n, i) => ({
      id: n.id,
      position: { x: i % 2 === 0 ? 50 : 350, y: i * 120 },
      data: {
        label: (
          <Box sx={{ textAlign: 'center', p: 0.5 }}>
            <Typography variant="caption" sx={{ color: 'rgba(255,255,255,0.8)', textTransform: 'uppercase' }}>
              {n.nodeType.replace('-', ' ')}
            </Typography>
            <Typography variant="body2" fontWeight={700} color="white">{n.label}</Typography>
            {n.ticker && (
              <Typography variant="caption" sx={{ color: 'rgba(255,255,255,0.9)', fontFamily: 'monospace' }}>
                {n.ticker}
              </Typography>
            )}
          </Box>
        ),
        slug: n.slug,
        nodeType: n.nodeType,
      },
      style: {
        background: nodeColors[n.nodeType] ?? '#546e7a',
        color: '#fff',
        border: 'none',
        borderRadius: 12,
        padding: 8,
        minWidth: 180,
        cursor: n.slug ? 'pointer' : 'default',
      },
    }));

    const flowEdges: Edge[] = graph.edges.map((e) => ({
      id: e.id,
      source: e.source,
      target: e.target,
      label: e.label,
      animated: e.label.includes('confused'),
      style: e.label.includes('confused') ? { stroke: '#d32f2f' } : undefined,
      markerEnd: { type: MarkerType.ArrowClosed },
      labelStyle: { fontSize: 11, fontWeight: 600 },
    }));

    return { nodes: flowNodes, edges: flowEdges };
  }, [graph]);

  return (
    <Card>
      <CardContent>
        <Typography variant="h6" gutterBottom>Ownership Graph</Typography>
        <Box sx={{ height: 400, borderRadius: 2, overflow: 'hidden', border: 1, borderColor: 'divider' }}>
          <ReactFlow
            nodes={nodes}
            edges={edges}
            fitView
            onNodeClick={(_, node) => {
              const slug = node.data.slug as string | undefined;
              const nodeType = node.data.nodeType as string;
              if (slug && nodeType !== 'wrong-company') {
                navigate(nodeType === 'brand' ? `/brand/${slug}` : `/company/${slug}`);
              }
            }}
            nodesDraggable={false}
            proOptions={{ hideAttribution: true }}
          >
            <Background />
            <Controls />
          </ReactFlow>
        </Box>
      </CardContent>
    </Card>
  );
}
