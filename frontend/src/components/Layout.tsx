import { Link as RouterLink } from 'react-router-dom';
import {
  AppBar,
  Box,
  Button,
  Container,
  Link,
  Toolbar,
  Typography,
} from '@mui/material';
import AccountTreeIcon from '@mui/icons-material/AccountTree';
import { useAuth } from '@/context/AuthContext';

export default function Layout({ children }: { children: React.ReactNode }) {
  const { isAuthenticated, user, logout } = useAuth();

  return (
    <Box sx={{ display: 'flex', flexDirection: 'column', minHeight: '100vh' }}>
      <AppBar position="sticky" color="inherit" elevation={0} sx={{ borderBottom: 1, borderColor: 'divider' }}>
        <Toolbar>
          <AccountTreeIcon color="primary" sx={{ mr: 1.5 }} />
          <Box sx={{ flexGrow: 1 }}>
            <Link component={RouterLink} to="/" underline="none" color="inherit">
              <Typography variant="h6" fontWeight={700}>Brand2Parent</Typography>
            </Link>
            <Typography variant="caption" color="text.secondary" display="block">
              Discover who owns the brands you use
            </Typography>
          </Box>
          {isAuthenticated ? (
            <Box sx={{ display: 'flex', alignItems: 'center', gap: 2 }}>
              <Typography variant="body2" color="text.secondary">{user?.fullName}</Typography>
              <Button size="small" onClick={logout}>Logout</Button>
            </Box>
          ) : (
            <Button component={RouterLink} to="/login" variant="outlined" size="small">
              Sign in
            </Button>
          )}
        </Toolbar>
      </AppBar>

      <Box component="main" sx={{ flexGrow: 1 }}>{children}</Box>

      <Box component="footer" sx={{ py: 3, borderTop: 1, borderColor: 'divider', bgcolor: 'background.paper' }}>
        <Container maxWidth="lg">
          <Typography variant="body2" color="text.secondary" align="center">
            Brand2Parent helps retail investors discover corporate ownership and stock information.
            Data is for educational purposes only — not financial advice.
          </Typography>
        </Container>
      </Box>
    </Box>
  );
}
