package iotstar.vn.service.impl;

import java.util.List;

import iotstar.vn.dao.impl.VideoDao;
import iotstar.vn.entity.Video;
import iotstar.vn.service.IVideoService;

public class VideoServiceImpl implements IVideoService {

    VideoDao videoDao = new VideoDao();

    @Override
    public void insert(Video video) {
        videoDao.insert(video);
    }

    @Override
    public void update(Video video) {
        videoDao.update(video);
    }

    @Override
    public void delete(String videoId) throws Exception {
        videoDao.delete(videoId);
    }

    @Override
    public Video findById(String videoId) {
        return videoDao.findById(videoId);
    }

    @Override
    public List<Video> findAll() {
        return videoDao.findAll();
    }
}
