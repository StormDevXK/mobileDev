package ru.mirea.gushchinnm.mireaproject

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.graphics.BitmapFactory
import android.os.Bundle
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SeekBar
import androidx.fragment.app.Fragment
import ru.mirea.gushchinnm.mireaproject.databinding.FragmentMusicPlayerBinding

class MusicPlayerFragment : Fragment() {
    private var _binding: FragmentMusicPlayerBinding? = null
    private val binding get() = _binding!!

    private var musicService: MusicPlayerService? = null
    private var isBound = false

    private val handler = Handler(Looper.getMainLooper())

    private val serviceConnection = object : ServiceConnection {
        override fun onServiceConnected(name: ComponentName?, service: IBinder?) {
            val binder = service as MusicPlayerService.LocalBinder
            musicService = binder.getService()
            isBound = true
            setupMusicUI()
        }

        override fun onServiceDisconnected(name: ComponentName?) {
            isBound = false
        }
    }

    private val updateSeekBarTask = object : Runnable {
        override fun run() {
            if (isBound && musicService != null) {
                val currentPos = musicService!!.getCurrentPosition()
                binding.seekBar.progress = currentPos
                binding.tvCurrentTime.text = formatTime(currentPos)
            }
            handler.postDelayed(this, 1000) // Повторяем через 1 сек
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMusicPlayerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val intent = Intent(requireContext(), MusicPlayerService::class.java)
        requireContext().startForegroundService(intent)

        requireContext().bindService(intent, serviceConnection, Context.BIND_AUTO_CREATE)

        binding.btnPlay.setOnClickListener {
            musicService?.playMusic()
        }

        binding.btnPause.setOnClickListener {
            musicService?.pauseMusic()
        }

        binding.btnStop.setOnClickListener {
            musicService?.stopMusic()
            binding.seekBar.progress = 0
            binding.tvCurrentTime.text = formatTime(0)
        }

        binding.seekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                if (fromUser) {
                    musicService?.seekTo(progress)
                    binding.tvCurrentTime.text = formatTime(progress)
                }
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })
    }

    private fun setupMusicUI() {
        val duration = musicService?.getDuration() ?: 0
        binding.seekBar.max = duration
        binding.tvTotalTime.text = formatTime(duration)

        val metadata = musicService?.getTrackMetadata()
        if (metadata != null) {
            binding.tvTrackName.text = metadata.title
            binding.tvArtistName.text = metadata.artist

            if (metadata.art != null) {
                val bitmap = BitmapFactory.decodeByteArray(metadata.art, 0, metadata.art.size)
                binding.ivCover.setImageBitmap(bitmap)
            } else {
                binding.ivCover.setImageResource(android.R.drawable.ic_menu_gallery)
            }
        }

        handler.post(updateSeekBarTask)
    }

    private fun formatTime(millis: Int): String {
        val seconds = (millis / 1000) % 60
        val minutes = (millis / 1000) / 60
        return String.format("%02d:%02d", minutes, seconds)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        handler.removeCallbacks(updateSeekBarTask)
        if (isBound) {
            requireContext().unbindService(serviceConnection)
            isBound = false
        }
        _binding = null
    }
}