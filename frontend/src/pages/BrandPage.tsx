import { Link as RouterLink, useParams } from 'react-router-dom';
import {
  Box,
  Chip,
  CircularProgress,
  Container,
  Grid2 as Grid,
  Link,
  Typography,
} from '@mui/material';
import { useQuery } from '@tanstack/react-query';
import SearchBar from '@/components/SearchBar';
import ConfusionAlert from '@/components/ConfusionAlert';
import StockCard from '@/components/StockCard';
import OwnershipGraph from '@/components/OwnershipGraph';
import { getBrand } from '@/api/discovery';

export default function BrandPage() {
  const { slug } = useParams<{ slug: string }>();
  const { data, isLoading, error } = useQuery({
    queryKey: ['brand', slug],
    queryFn: () => getBrand(slug!),
    enabled: !!slug,
  });

  if (isLoading) {
    return (
      <Box sx={{ display: 'flex', justifyContent: 'center', py: 8 }}>
        <CircularProgress />
      </Box>
    );
  }

  if (error || !data) {
    return (
      <Container sx={{ py: 8, textAlign: 'center' }}>
        <Typography color="error" gutterBottom>Brand not found</Typography>
        <Link component={RouterLink} to="/">← Back to search</Link>
      </Container>
    );
  }

  const investCompany = data.investableCompany ?? data.owners[0]?.company ?? null;

  return (
    <Container maxWidth="lg" sx={{ py: 4 }}>
      <Link component={RouterLink} to="/" sx={{ display: 'inline-block', mb: 2 }}>
        ← Back to search
      </Link>

      <Box sx={{ mb: 3 }}>
        <SearchBar size="small" />
      </Box>

      <Box sx={{ mb: 3 }}>
        <Box sx={{ display: 'flex', alignItems: 'center', gap: 1, mb: 1 }}>
          <Typography variant="h4">{data.brand.name}</Typography>
          <Chip label="brand" color="primary" size="small" />
        </Box>
        {data.brand.category && (
          <Typography color="text.secondary">{data.brand.category}</Typography>
        )}
        {data.brand.description && (
          <Typography color="text.secondary" sx={{ mt: 1 }}>{data.brand.description}</Typography>
        )}
      </Box>

      <ConfusionAlert confusions={data.confusions} />

      <Grid container spacing={3}>
        <Grid size={{ xs: 12, lg: 6 }}>
          <OwnershipGraph graph={data.graph} />
        </Grid>
        <Grid size={{ xs: 12, lg: 6 }}>
          <StockCard company={investCompany} />
        </Grid>
      </Grid>

      {data.brand.aliases.length > 0 && (
        <Box sx={{ mt: 3, p: 2, bgcolor: 'background.paper', borderRadius: 2, border: 1, borderColor: 'divider' }}>
          <Typography variant="body2" color="text.secondary">
            Also known as: <strong>{data.brand.aliases.join(', ')}</strong>
          </Typography>
        </Box>
      )}
    </Container>
  );
}
