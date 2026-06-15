import { Link as RouterLink } from 'react-router-dom';
import {
  Box,
  Card,
  CardContent,
  Divider,
  Grid2 as Grid,
  Link,
  Typography,
} from '@mui/material';
import type { Company } from '@/types';
import InvestmentBadge from './InvestmentBadge';

export default function StockCard({ company }: { company: Company | null }) {
  if (!company) return null;

  return (
    <Card>
      <CardContent>
        <Typography variant="h6" gutterBottom>Investment Information</Typography>
        <Box sx={{ mb: 2 }}>
          <InvestmentBadge isPublic={company.isPublic} ticker={company.ticker} exchange={company.exchange} />
        </Box>

        {company.isPublic ? (
          <Grid container spacing={2}>
            <Grid size={6}>
              <Typography variant="caption" color="text.secondary">Ticker</Typography>
              <Typography variant="h6" fontFamily="monospace">{company.ticker}</Typography>
            </Grid>
            <Grid size={6}>
              <Typography variant="caption" color="text.secondary">Exchange</Typography>
              <Typography fontWeight={600}>{company.exchange}</Typography>
            </Grid>
            <Grid size={6}>
              <Typography variant="caption" color="text.secondary">Country</Typography>
              <Typography fontWeight={600}>{company.country}</Typography>
            </Grid>
            <Grid size={6}>
              <Typography variant="caption" color="text.secondary">Sector</Typography>
              <Typography fontWeight={600}>{company.sector}</Typography>
            </Grid>
          </Grid>
        ) : (
          <Typography variant="body2" color="text.secondary">
            This company is privately held or not listed on public stock exchanges.
            You cannot purchase shares directly.
          </Typography>
        )}

        {company.description && (
          <>
            <Divider sx={{ my: 2 }} />
            <Typography variant="body2" color="text.secondary">{company.description}</Typography>
          </>
        )}

        <Link component={RouterLink} to={`/company/${company.slug}`} sx={{ mt: 2, display: 'inline-block' }}>
          View full company profile →
        </Link>
      </CardContent>
    </Card>
  );
}
