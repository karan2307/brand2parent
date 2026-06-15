import { Alert, AlertTitle, List, ListItem, ListItemText } from '@mui/material';
import type { Confusion } from '@/types';

export default function ConfusionAlert({ confusions }: { confusions: Confusion[] }) {
  if (!confusions.length) return null;

  return (
    <Alert severity="error" sx={{ mb: 3 }}>
      <AlertTitle>Common Investor Mistakes</AlertTitle>
      <List dense disablePadding>
        {confusions.map((c, i) => (
          <ListItem key={i} disableGutters>
            <ListItemText
              primary={c.wrongCompany ? `Don't confuse with: ${c.wrongCompany.name}${c.wrongCompany.ticker ? ` (${c.wrongCompany.ticker})` : ''}` : undefined}
              secondary={c.reason}
            />
          </ListItem>
        ))}
      </List>
    </Alert>
  );
}
