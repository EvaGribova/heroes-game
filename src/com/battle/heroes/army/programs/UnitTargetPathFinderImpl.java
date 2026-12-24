package com.battle.heroes.army.programs;

import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.Edge;
import com.battle.heroes.army.programs.UnitTargetPathFinder;

import java.util.ArrayList;
import java.util.List;

public class UnitTargetPathFinderImpl implements UnitTargetPathFinder {
    @Override
    public List<Edge> getTargetPath(Unit attackUnit, Unit targetUnit, List<Unit> existingUnitList) {
        int width = 27;
        int height = 21;

        boolean[][] blocked = new boolean[width][height];
        for (Unit u : existingUnitList) {
            if (u != attackUnit && u != targetUnit && u.isAlive()) {
                int x = u.getxCoordinate();
                int y = u.getyCoordinate();
                if (x >= 0 && x < width && y >= 0 && y < height) {
                    blocked[x][y] = true;
                }
            }
        }

        int sx = attackUnit.getxCoordinate();
        int sy = attackUnit.getyCoordinate();
        int tx = targetUnit.getxCoordinate();
        int ty = targetUnit.getyCoordinate();

        int[][] dist = new int[width][height];
        int[][][] parent = new int[width][height][2];
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                dist[x][y] = -1;
            }
        }

        java.util.ArrayDeque<int[]> queue = new java.util.ArrayDeque<>();
        dist[sx][sy] = 0;
        queue.add(new int[]{sx, sy});

        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};

        boolean found = false;
        while (!queue.isEmpty() && !found) {
            int[] cell = queue.poll();
            int cx = cell[0], cy = cell[1];
            for (int d = 0; d < 8; d++) {
                int nx = cx + dx[d];
                int ny = cy + dy[d];
                if (nx < 0 || nx >= width || ny < 0 || ny >= height) continue;
                if (dist[nx][ny] != -1) continue;
                if (blocked[nx][ny]) continue;
                if (nx == tx && ny == ty) {
                    dist[nx][ny] = dist[cx][cy] + 1;
                    parent[nx][ny][0] = cx;
                    parent[nx][ny][1] = cy;
                    found = true;
                    break;
                }
                dist[nx][ny] = dist[cx][cy] + 1;
                parent[nx][ny][0] = cx;
                parent[nx][ny][1] = cy;
                queue.add(new int[]{nx, ny});
            }
        }

        if (!found) {
            return new ArrayList<>();
        }

        List<Edge> path = new ArrayList<>();
        int cx = tx, cy = ty;
        while (cx != sx || cy != sy) {
            path.add(new Edge(cx, cy));
            int px = parent[cx][cy][0];
            int py = parent[cx][cy][1];
            cx = px;
            cy = py;
        }
        path.add(new Edge(sx, sy));
        java.util.Collections.reverse(path);
        return path;
    }
}
