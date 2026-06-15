import { Link as RouterLink, useParams } from 'react-router-dom';
import {
  Alert,
  Box,
  Card,
  CardActionArea,
  CardContent,
  Chip,
  CircularProgress,
  Container,
  Divider,
  Grid2 as Grid,
  Link,
  Typography,
} from '@mui/material';
import OpenInNewIcon from '@mui/icons-material/OpenInNew';
import { useQuery } from '@tanstack/react-query';
import SearchBar from '@/components/SearchBar';
import InvestmentBadge from '@/components/InvestmentBadge';
import { getCompany } from '@/api/discovery';

export default function CompanyPage() {
  const { slug } = useParams<{ slug: string }>();
  const { data, isLoading, error } = useQuery({
    queryKey: ['company', slug],
    queryFn: () => getCompany(slug!),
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
        <Typography color="error" gutterBottom>Company not found</Typography>
        <Link component={RouterLink} to="/">← Back to search</Link>
      </Container>
    );
  }

  const c = data.company;

  return (
    <Container maxWidth="lg" sx={{ py: 4 }}>
      <Link component={RouterLink} to="/" sx={{ display: 'inline-block', mb: 2 }}>
        ← Back to search
      </Link>

      <Box sx={{ mb: 3 }}>
        <SearchBar size="small" />
      </Box>

      <Card sx={{ mb: 3 }}>
        <CardContent>
          <Box sx={{ display: 'flex', flexWrap: 'wrap', justifyContent: 'space-between', gap: 2, mb: 2 }}>
            <Box>
              <Box sx={{ display: 'flex', alignItems: 'center', gap: 1, mb: 0.5 }}>
                <Typography variant="h4">{c.name}</Typography>
                <Chip label="company" size="small" />
              </Box>
              {c.sector && (
                <Typography color="text.secondary">{c.sector} · {c.country}</Typography>
              )}
            </Box>
            <InvestmentBadge isPublic={c.isPublic} ticker={c.ticker} exchange={c.exchange} />
          </Box>

          {c.description && (
            <Typography color="text.secondary" sx={{ mb: 2 }}>{c.description}</Typography>
          )}

          {c.isPublic && (
            <Grid container spacing={2} sx={{ p: 2, bgcolor: 'action.hover', borderRadius: 2 }}>
              <Grid size={3}>
                <Typography variant="caption" color="text.secondary">Ticker</Typography>
                <Typography variant="h6" fontFamily="monospace">{c.ticker}</Typography>
              </Grid>
              <Grid size={3}>
                <Typography variant="caption" color="text.secondary">Exchange</Typography>
                <Typography fontWeight={600}>{c.exchange}</Typography>
              </Grid>
              <Grid size={3}>
                <Typography variant="caption" color="text.secondary">Country</Typography>
                <Typography fontWeight={600}>{c.country}</Typography>
              </Grid>
              <Grid size={3}>
                <Typography variant="caption" color="text.secondary">Sector</Typography>
                <Typography fontWeight={600}>{c.sector}</Typography>
              </Grid>
            </Grid>
          )}

          {c.website && (
            <Link href={c.website} target="_blank" rel="noopener noreferrer" sx={{ mt: 2, display: 'inline-flex', alignItems: 'center', gap: 0.5 }}>
              Visit website <OpenInNewIcon fontSize="small" />
            </Link>
          )}
        </CardContent>
      </Card>

      {data.confusions.length > 0 && (
        <Alert severity="warning" sx={{ mb: 3 }}>
          <Typography fontWeight={600} gutterBottom>Investor Notes</Typography>
          {data.confusions.map((cf, i) => (
            <Typography key={i} variant="body2">{cf.reason}</Typography>
          ))}
        </Alert>
      )}

      {data.brands.length > 0 && (
        <>
          <Divider sx={{ mb: 3 }} />
          <Typography variant="h5" gutterBottom>Brands & Products ({data.brands.length})</Typography>
          <Grid container spacing={2}>
            {data.brands.map((b) => (
              <Grid key={b.slug} size={{ xs: 12, sm: 6 }}>
                <Card>
                  <CardActionArea component={RouterLink} to={`/brand/${b.slug}`}>
                    <CardContent>
                      <Typography variant="h6">{b.name}</Typography>
                      <Typography variant="body2" color="text.secondary">{b.category}</Typography>
                      <Chip label={b.relationship} size="small" sx={{ mt: 1 }} />
                    </CardContent>
                  </CardActionArea>
                </Card>
              </Grid>
            ))}
          </Grid>
        </>
      )}
    </Container>
  );
}
