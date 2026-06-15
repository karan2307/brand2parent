import { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import {
  Autocomplete,
  Box,
  Chip,
  CircularProgress,
  InputAdornment,
  TextField,
} from '@mui/material';
import SearchIcon from '@mui/icons-material/Search';
import { useQuery } from '@tanstack/react-query';
import { search } from '@/api/discovery';
import type { SearchResult } from '@/types';

interface SearchBarProps {
  autoFocus?: boolean;
  size?: 'small' | 'medium';
}

export default function SearchBar({ autoFocus = false, size = 'medium' }: SearchBarProps) {
  const [input, setInput] = useState('');
  const [debounced, setDebounced] = useState('');
  const navigate = useNavigate();

  useEffect(() => {
    const timer = setTimeout(() => setDebounced(input.trim()), 300);
    return () => clearTimeout(timer);
  }, [input]);

  const { data, isFetching } = useQuery({
    queryKey: ['search', debounced],
    queryFn: () => search(debounced),
    enabled: debounced.length > 0,
  });

  const options = data?.results ?? [];

  return (
    <Autocomplete
      freeSolo
      options={options}
      loading={isFetching}
      inputValue={input}
      onInputChange={(_, value) => setInput(value)}
      onChange={(_, value) => {
        if (value && typeof value !== 'string') {
          navigate(`/${value.type}/${value.slug}`);
          setInput('');
        }
      }}
      getOptionLabel={(option) => (typeof option === 'string' ? option : option.name)}
      filterOptions={(x) => x}
      renderOption={(props, option) => (
        <Box component="li" {...props} key={`${option.type}-${option.slug}`}>
          <Box sx={{ flexGrow: 1 }}>
            <Box sx={{ display: 'flex', alignItems: 'center', gap: 1 }}>
              <strong>{option.name}</strong>
              <Chip label={option.type} size="small" color="primary" variant="outlined" />
            </Box>
            {option.type === 'brand' && option.ownerName && (
              <Box sx={{ fontSize: '0.85rem', color: 'text.secondary' }}>
                Owned by {option.ownerName}
              </Box>
            )}
            {option.type === 'company' && option.sector && (
              <Box sx={{ fontSize: '0.85rem', color: 'text.secondary' }}>{option.sector}</Box>
            )}
          </Box>
          {option.isPublic && option.ticker ? (
            <Chip label={option.ticker} size="small" color="success" />
          ) : (
            <Chip label={option.type === 'brand' ? 'Check owner' : 'Private'} size="small" />
          )}
        </Box>
      )}
      renderInput={(params) => (
        <TextField
          {...params}
          placeholder="Search products, brands, or companies…"
          autoFocus={autoFocus}
          size={size}
          InputProps={{
            ...params.InputProps,
            startAdornment: (
              <InputAdornment position="start">
                <SearchIcon color="action" />
              </InputAdornment>
            ),
            endAdornment: (
              <>
                {isFetching ? <CircularProgress color="inherit" size={20} /> : null}
                {params.InputProps.endAdornment}
              </>
            ),
          }}
        />
      )}
    />
  );
}
