import { Link as RouterLink } from 'react-router-dom';
import {
  Box,
  Card,
  CardActionArea,
  CardContent,
  Chip,
  Container,
  Grid2 as Grid,
  Typography,
} from '@mui/material';
import { useQuery } from '@tanstack/react-query';
import SearchBar from '@/components/SearchBar';
import InvestmentBadge from '@/components/InvestmentBadge';
import { getFeatured, getStats } from '@/api/discovery';

const reasons = [
  { title: 'Name mismatch', desc: 'Melody toffee is by Parle Products, not Parle Industries (a glass company).' },
  { title: 'No separate stock', desc: 'Instagram is owned by Meta — there is no Instagram stock to buy.' },
  { title: 'Private ownership', desc: 'Amul is a cooperative brand with no publicly listed shares.' },
];

export default function HomePage() {
  const { data: stats } = useQuery({ queryKey: ['stats'], queryFn: getStats });
  const { data: featuredData } = useQuery({ queryKey: ['featured'], queryFn: getFeatured });

  return (
    <Box>
      <Box
        sx={{
          background: 'linear-gradient(135deg, #e3f2fd 0%, #f4f6f8 60%)',
          py: { xs: 6, md: 10 },
        }}
      >
        <Container maxWidth="md" sx={{ textAlign: 'center' }}>
          <Chip label="Brand-to-Parent Discovery" color="primary" variant="outlined" sx={{ mb: 2 }} />
          <Typography variant="h3" component="h1" gutterBottom>
            Who really owns the brands you use?
          </Typography>
          <Typography variant="h6" color="text.secondary" sx={{ mb: 4, fontWeight: 400 }}>
            Search any product, brand, or company to uncover ownership structure,
            avoid investing mistakes, and find the right stock.
          </Typography>
          <SearchBar autoFocus />

          {stats && (
            <Box sx={{ display: 'flex', justifyContent: 'center', gap: 4, mt: 4 }}>
              <Typography variant="body2" color="text.secondary">
                <strong>{stats.brands}</strong> brands
              </Typography>
              <Typography variant="body2" color="text.secondary">
                <strong>{stats.companies}</strong> companies
              </Typography>
              <Typography variant="body2" color="text.secondary">
                <strong>{stats.publicCompanies}</strong> publicly listed
              </Typography>
            </Box>
          )}
        </Container>
      </Box>

      <Container maxWidth="lg" sx={{ py: 6 }}>
        <Typography variant="h5" gutterBottom>Why investors get confused</Typography>
        <Typography color="text.secondary" sx={{ mb: 3 }}>
          Product names rarely match company names. Here are real examples:
        </Typography>

        <Grid container spacing={2} sx={{ mb: 6 }}>
          {reasons.map((r) => (
            <Grid key={r.title} size={{ xs: 12, md: 4 }}>
              <Card>
                <CardContent>
                  <Typography variant="subtitle1" fontWeight={600} gutterBottom>{r.title}</Typography>
                  <Typography variant="body2" color="text.secondary">{r.desc}</Typography>
                </CardContent>
              </Card>
            </Grid>
          ))}
        </Grid>

        <Typography variant="h5" gutterBottom>Popular searches</Typography>
        <Grid container spacing={2}>
          {featuredData?.featured.map((item) => (
            <Grid key={item.brand.slug} size={{ xs: 12, sm: 6, md: 4 }}>
              <Card>
                <CardActionArea component={RouterLink} to={`/brand/${item.brand.slug}`}>
                  <CardContent>
                    <Box sx={{ display: 'flex', justifyContent: 'space-between', mb: 1 }}>
                      <Typography variant="h6">{item.brand.name}</Typography>
                      <Chip label={item.brand.category} size="small" />
                    </Box>
                    <Typography variant="body2" color="text.secondary" sx={{ mb: 2 }}>
                      Owned by {item.owners[0]?.company.name}
                    </Typography>
                    <InvestmentBadge
                      isPublic={item.investmentAvailable}
                      ticker={item.investableCompany?.ticker}
                      exchange={item.investableCompany?.exchange}
                    />
                  </CardContent>
                </CardActionArea>
              </Card>
            </Grid>
          ))}
        </Grid>
      </Container>
    </Box>
  );
}
