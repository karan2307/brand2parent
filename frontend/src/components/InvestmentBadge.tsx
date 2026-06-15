import { Chip } from '@mui/material';
import CheckCircleIcon from '@mui/icons-material/CheckCircle';
import WarningAmberIcon from '@mui/icons-material/WarningAmber';

interface InvestmentBadgeProps {
  isPublic: boolean;
  ticker?: string | null;
  exchange?: string | null;
}

export default function InvestmentBadge({ isPublic, ticker, exchange }: InvestmentBadgeProps) {
  if (isPublic && ticker) {
    return (
      <Chip
        icon={<CheckCircleIcon />}
        label={`Investable · ${ticker}${exchange ? ` (${exchange})` : ''}`}
        color="success"
        variant="outlined"
      />
    );
  }

  return (
    <Chip
      icon={<WarningAmberIcon />}
      label="Not directly investable"
      color="warning"
      variant="outlined"
    />
  );
}
